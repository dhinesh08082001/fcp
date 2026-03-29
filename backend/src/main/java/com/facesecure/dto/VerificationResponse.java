package com.facesecure.dto;

public class VerificationResponse {
    
    private boolean success;
    private String message;
    private String matchedUserName;
    private double accuracy;

    // Constructors
    public VerificationResponse(boolean success, String message, String matchedUserName, double accuracy) {
        this.success = success;
        this.message = message;
        this.matchedUserName = matchedUserName;
        this.accuracy = accuracy;
    }

    public static VerificationResponse fail(String message) {
        return new VerificationResponse(false, message, null, 0.0);
    }

    // Getters and Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getMatchedUserName() { return matchedUserName; }
    public void setMatchedUserName(String matchedUserName) { this.matchedUserName = matchedUserName; }

    public double getAccuracy() { return accuracy; }
    public void setAccuracy(double accuracy) { this.accuracy = accuracy; }
}
