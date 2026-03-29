package com.facesecure.controller;

import com.facesecure.dto.VerificationRequest;
import com.facesecure.dto.VerificationResponse;
import com.facesecure.service.FraudDetectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/attendance")
public class AttendanceController {

    @Autowired
    private FraudDetectionService fraudDetectionService;

    /**
     * Endpoint to verify an incoming face scan from the frontend.
     * This receives the user data, embedded 128-D vector, liveness score, and emotion.
     */
    @PostMapping("/verify")
    public ResponseEntity<VerificationResponse> verifyAttendance(@RequestBody VerificationRequest request) {
        // Pass the request off to our Fraud Detection Engine
        VerificationResponse response = fraudDetectionService.processVerification(request);
        
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            // Return 403 Forbidden if a fraudulent attempt (like proxy or liveness check fail) is detected
            return ResponseEntity.status(403).body(response);
        }
    }
}
