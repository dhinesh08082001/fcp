package com.facesecure.repository;

import com.facesecure.model.AttendanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AttendanceLogRepository extends JpaRepository<AttendanceLog, Long> {
    
    // Finds the most recent check-in for a specific user to prevent duplicate rapid scans
    @Query(value = "SELECT * FROM attendance_logs WHERE user_id = ?1 ORDER BY check_in_time DESC LIMIT 1", nativeQuery = true)
    Optional<AttendanceLog> findLatestLogForUser(Long userId);
}
