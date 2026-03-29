package com.facesecure.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_alerts")
public class FraudAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Optional: Only populated if the system guessed *who* they were trying to proxy
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attempted_user_id", nullable = true)
    private User attemptedUser;

    @Column(nullable = false)
    private String alertType; // PROXY_ATTEMPT, LIVENESS_FAILED, UNKNOWN_FACE, TIMING_ANOMALY

    private Double confidenceScore;

    private String snapshotUrl; // Evidence image link

    private LocalDateTime alertTime = LocalDateTime.now();

    private boolean resolved = false;

    // Getters and Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getAttemptedUser() { return attemptedUser; }
    public void setAttemptedUser(User attemptedUser) { this.attemptedUser = attemptedUser; }

    public String getAlertType() { return alertType; }
    public void setAlertType(String alertType) { this.alertType = alertType; }

    public Double getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }

    public String getSnapshotUrl() { return snapshotUrl; }
    public void setSnapshotUrl(String snapshotUrl) { this.snapshotUrl = snapshotUrl; }

    public LocalDateTime getAlertTime() { return alertTime; }
    public void setAlertTime(LocalDateTime alertTime) { this.alertTime = alertTime; }

    public boolean isResolved() { return resolved; }
    public void setResolved(boolean resolved) { this.resolved = resolved; }
}
