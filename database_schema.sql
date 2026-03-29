-- FaceSecure Attendance Pro: MySQL Database Schema

-- 1. Create the Database
CREATE DATABASE IF NOT EXISTS facesecure_db;
USE facesecure_db;

-- 2. Users / Students Table
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    role ENUM('STUDENT', 'STAFF', 'ADMIN') DEFAULT 'STUDENT',
    department VARCHAR(50),
    face_embedding_data TEXT NOT NULL, -- JSON or Binary array of 128D face vector
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('ACTIVE', 'SUSPENDED') DEFAULT 'ACTIVE'
);

-- 3. Attendance Logs
CREATE TABLE IF NOT EXISTS attendance_logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    check_in_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    confidence_score DECIMAL(5, 2) NOT NULL, -- e.g., 99.85 for match accuracy
    emotion_detected VARCHAR(30), -- e.g., 'Happy', 'Neutral', 'Stressed'
    status ENUM('PRESENT', 'LATE', 'ABSENT') DEFAULT 'PRESENT',
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- 4. Fraud and Proxy Detection Logs
-- This is the unique backend feature for identifying proxy/spoof attempts.
CREATE TABLE IF NOT EXISTS fraud_alerts (
    alert_id INT AUTO_INCREMENT PRIMARY KEY,
    attempted_user_id INT NULL, -- NULL if totally unknown face, populated if someone tried to proxy a known user
    alert_type ENUM('PROXY_ATTEMPT', 'LIVENESS_FAILED', 'UNKNOWN_FACE', 'RAPID_LOCATION_CHANGE') NOT NULL,
    confidence_score DECIMAL(5, 2), -- The low score that triggered the alert
    snapshot_url VARCHAR(255), -- Link to the saved image of the fraudulent attempt (e.g., S3 bracket or local file)
    alert_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    resolved BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (attempted_user_id) REFERENCES users(user_id) ON DELETE SET NULL
);

-- 5. Analytics (Optional: Daily Aggregation View)
CREATE OR REPLACE VIEW daily_attendance_stats AS
SELECT 
    DATE(check_in_time) as attendance_date,
    COUNT(DISTINCT user_id) as total_present,
    (SELECT COUNT(*) FROM fraud_alerts WHERE DATE(alert_time) = DATE(attendance_logs.check_in_time)) as total_fraud_attempts
FROM attendance_logs
GROUP BY DATE(check_in_time);

-- ==========================================
-- DUMMY DATA FOR TESTING
-- ==========================================
INSERT INTO users (full_name, role, department, face_embedding_data) VALUES 
('Emma Watson', 'STUDENT', 'Computer Science', '[0.12, 0.45, ... 128 vectors]'),
('James Chen', 'STUDENT', 'Engineering', '[0.92, 0.11, ... 128 vectors]'),
('Sarah Miller', 'STAFF', 'Administration', '[0.33, 0.76, ... 128 vectors]');

INSERT INTO attendance_logs (user_id, confidence_score, emotion_detected) VALUES 
(1, 98.50, 'Happy'),
(2, 95.20, 'Neutral'),
(3, 99.10, 'Stressed');

INSERT INTO fraud_alerts (attempted_user_id, alert_type, confidence_score, snapshot_url) VALUES 
(NULL, 'LIVENESS_FAILED', 12.50, '/assets/fraud/attempt_001.jpg');
