package com.project.infrastructure.repository;

import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.model.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface UserSessionRepository extends JpaRepository<UserSession, Long>, JpaSpecificationExecutor<UserSession> {


    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query(value = "DELETE FROM UserSession us WHERE us.expireAt <= :now")
    int clearExpired(@Param("now")LocalDateTime now);


    @Query(value = "SELECT session_id FROM user_sessions WHERE user_id = :userId", nativeQuery = true)
    List<Long> getAllSessionIdFromUserId(@Param("userId") Long userId);


    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "DELETE FROM UserSession us WHERE us.userAccount = :userAccount")
    int clearSession(@Param("userAccount") UserAccount userAccount);


}
