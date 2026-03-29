package com.facesecure.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_logs")
public class AttendanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDateTime checkInTime = LocalDateTime.now();

    @Column(nullable = false)
    private Double confidenceScore;

    private String emotionDetected; // e.g., 'Happy', 'Stressed'

    private String status = "PRESENT";

    // Getters and Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public LocalDateTime getCheckInTime() { return checkInTime; }
    public void setCheckInTime(LocalDateTime checkInTime) { this.checkInTime = checkInTime; }

    public Double getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }

    public String getEmotionDetected() { return emotionDetected; }
    public void setEmotionDetected(String emotionDetected) { this.emotionDetected = emotionDetected; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
