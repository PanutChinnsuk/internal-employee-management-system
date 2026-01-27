package com.project.infrastructure.repository;


import com.project.infrastructure.model.TwoFactorCode;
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
public interface TwoFactorCodeRepository extends JpaRepository<TwoFactorCode, Long> {


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<TwoFactorCode> findBySessionId(Long sessionId);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query(value = "DELETE FROM TwoFactorCode tfc WHERE tfc.expireAt <= :now")
    int clearExpired(@Param("now")LocalDateTime now);
}
