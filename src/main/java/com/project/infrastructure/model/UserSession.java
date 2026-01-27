package com.project.infrastructure.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity

@Table(name = "user_sessions")
public class UserSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "session_id")
    private Long sessionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", updatable = false)
    private UserAccount userAccount;


    @NotBlank
    @Column(name = "session_token", nullable = false, updatable = false)
    private String sessionToken;

    @NotBlank
    @Column(name = "ip_address", nullable = false, updatable = false)
    private String ipAddress;

    @NotNull
    @Column(name = "expire_at", nullable = false)
    private LocalDateTime expireAt;




    protected UserSession() {

    }

    public UserSession(UserAccount userAccount,
                       String sessionToken,
                       String ipAddress,
                       LocalDateTime expireAt) {
        this.userAccount = userAccount;
        this.sessionToken = sessionToken;
        this.ipAddress = ipAddress;
        this.expireAt = expireAt;


    }



    public void changeExpireAt(LocalDateTime expireAt) {
        this.expireAt = expireAt;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }



    public String getIpAddress() {
        return ipAddress;
    }

    public LocalDateTime getExpireAt() {
        return expireAt;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public String getSessionToken() {
        return sessionToken;
    }
}
