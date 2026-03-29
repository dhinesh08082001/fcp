package com.facesecure.service;

import com.facesecure.dto.VerificationRequest;
import com.facesecure.dto.VerificationResponse;
import com.facesecure.model.AttendanceLog;
import com.facesecure.model.FraudAlert;
import com.facesecure.model.User;
import com.facesecure.repository.AttendanceLogRepository;
import com.facesecure.repository.FraudAlertRepository;
import com.facesecure.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class FraudDetectionService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    @Autowired
    private FraudAlertRepository fraudAlertRepository;

    // Thresholds for our Anti-Fraud Engine
    private static final double MIN_LIVENESS_SCORE = 0.85; // 85% confidence it's a real 3D face
    private static final double MIN_MATCH_CONFIDENCE = 0.90; // 90% Cosine Similarity to be considered a match

    public VerificationResponse processVerification(VerificationRequest request) {
        
        // --- 1. LIVENESS CHECK (Anti-Spoofing) ---
        // Prevents someone from holding up a photo to the camera
        if (request.getLivenessScore() < MIN_LIVENESS_SCORE) {
            logFraudAttempt(null, "LIVENESS_FAILED", request.getLivenessScore());
            return VerificationResponse.fail("Liveness check failed. Please remove masks/photos and try again.");
        }

        // --- 2. FACE MATCHING ---
        // In a real scenario, you iterate through embeddings using Cosine Similarity or use a vector database (like Pinecone/Qdrant)
        // For this demo, we simulate finding the best matching user
        User matchedUser = findBestMatch(request.getFaceEmbedding());
        
        if (matchedUser == null) {
            logFraudAttempt(null, "UNKNOWN_FACE", 0.0);
            return VerificationResponse.fail("Face not recognized in the system. Alert recorded.");
        }

        // --- 3. RAPID SCAN / PROXY CHECK ---
        // Ensure the matched user hasn't successfully checked in less than 2 minutes ago
        Optional<AttendanceLog> lastLog = attendanceLogRepository.findLatestLogForUser(matchedUser.getId());
        if (lastLog.isPresent()) {
            long minutesSinceLastScan = ChronoUnit.MINUTES.between(lastLog.get().getCheckInTime(), LocalDateTime.now());
            if (minutesSinceLastScan < 2) {
                logFraudAttempt(matchedUser, "RAPID_DUPLICATE_SCAN", 100.0);
                return VerificationResponse.fail("You have already checked in recently. Suspicious activity logged.");
            }
        }

        // --- 4. SUCCESS! LOG ATTENDANCE ---
        checkInUser(matchedUser, request.getEmotion(), 98.5); // Using 98.5% as simulated confidence
        return new VerificationResponse(true, "Successfully Verified!", matchedUser.getFullName(), 98.5);
    }

    /**
     * Compare the incoming 128-D vector with the DB. 
     * In production, use Euclidean distance or Cosine similarity.
     */
    private User findBestMatch(double[] incomingEmbedding) {
        List<User> allUsers = userRepository.findAll();
        // Simulation: Just return the first active user for testing, or null if empty
        if (!allUsers.isEmpty()) {
            return allUsers.get(0); 
        }
        return null;
    }

    private void logFraudAttempt(User attemptedUser, String reason, double score) {
        FraudAlert alert = new FraudAlert();
        alert.setAttemptedUser(attemptedUser);
        alert.setAlertType(reason);
        alert.setConfidenceScore(score);
        alert.setAlertTime(LocalDateTime.now());
        // For evidence, we would upload the frame from the frontend to S3 and save the URL
        alert.setSnapshotUrl("https://s3.bucket.url/fraud-images/temp.jpg"); 
        
        fraudAlertRepository.save(alert);
        System.out.println("🚨 FRAUD ALERT LOGGED: " + reason);
    }

    private void checkInUser(User user, String emotion, double confidence) {
        AttendanceLog log = new AttendanceLog();
        log.setUser(user);
        log.setEmotionDetected(emotion);
        log.setConfidenceScore(confidence);
        log.setCheckInTime(LocalDateTime.now());
        
        attendanceLogRepository.save(log);
        System.out.println("✅ Attendance Success for " + user.getFullName() + " (Feeling: " + emotion + ")");
    }
}
