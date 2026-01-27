package com.project.infrastructure.repository;

import com.project.infrastructure.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "DELETE FROM RefreshToken rt WHERE rt.expireAt <= :now")
    int clearExpired(@Param("now")LocalDateTime now);


    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query(value = "DELETE FROM RefreshToken rt WHERE rt.sessionId = :sessionId")
    int deleteBySessionId(@Param("sessionId") Long sessionId);
}
