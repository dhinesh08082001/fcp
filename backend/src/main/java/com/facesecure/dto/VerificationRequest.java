package com.facesecure.dto;

public class VerificationRequest {
    
    // The 128-D floating point embedding sent by the UI
    private double[] faceEmbedding;
    
    // A 0.0 to 1.0 score mapping to how likely this is a real 3D face (not a photo)
    private double livenessScore;
    
    // Detected emotion (Happy, Stressed, Neutral)
    private String emotion;

    public double[] getFaceEmbedding() { return faceEmbedding; }
    public void setFaceEmbedding(double[] faceEmbedding) { this.faceEmbedding = faceEmbedding; }

    public double getLivenessScore() { return livenessScore; }
    public void setLivenessScore(double livenessScore) { this.livenessScore = livenessScore; }

    public String getEmotion() { return emotion; }
    public void setEmotion(String emotion) { this.emotion = emotion; }
}
