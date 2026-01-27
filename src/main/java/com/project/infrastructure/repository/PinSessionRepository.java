package com.project.infrastructure.repository;


import com.project.infrastructure.model.PinSession;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface PinSessionRepository extends JpaRepository<PinSession, Long> {
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("DELETE FROM PinSession ps WHERE ps.expireAt <= :now")
    int clearExpired(@Param("now")LocalDateTime now);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<PinSession> findByPinId(Long pinId);
}
