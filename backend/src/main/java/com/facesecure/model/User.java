package com.facesecure.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    private String role;
    
    // The embedded facial features mapped out as a JSON string for MySQL storage
    @Column(columnDefinition = "TEXT", nullable = false)
    private String faceEmbeddingData;

    @Column(updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    private String status = "ACTIVE";

    // Getters and Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getFaceEmbeddingData() { return faceEmbeddingData; }
    public void setFaceEmbeddingData(String faceEmbeddingData) { this.faceEmbeddingData = faceEmbeddingData; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
