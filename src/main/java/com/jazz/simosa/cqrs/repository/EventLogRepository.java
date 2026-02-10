package com.jazz.simosa.cqrs.repository;

import com.jazz.simosa.cqrs.model.TblEventLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventLogRepository extends JpaRepository<TblEventLog, Long> {

    Optional<TblEventLog> findByUserIdAndEventTypeAndStatus(Long userId, String eventType, String status);

    List<TblEventLog> findByStatus(String status);
}