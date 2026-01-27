package com.project.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "two_factor_codes")
public class TwoFactorCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "session_id")
    private Long sessionId;


    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private UserAccount userAccount;

    @NotBlank
    @Column(name = "hashed_code", nullable = false, updatable = false)
    private String hashedCode;


    @NotNull
    @Column(name = "expire_at", nullable = false, updatable = false)
    private LocalDateTime expireAt;

    @NotBlank
    @Column(name = "ip_address", nullable = false, updatable = false)
    private String ipAddress;



    protected TwoFactorCode() {

    }


    public TwoFactorCode(UserAccount userAccount,
                         String hashedCode,
                         LocalDateTime expireAt,
                         String ipAddress) {
        this.userAccount = userAccount;
        this.hashedCode = hashedCode;
        this.expireAt = expireAt;
        this.ipAddress = ipAddress;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Fields are immutable.");
    }

    public Long getSessionId() {
        return sessionId;
    }



    public UserAccount getUserAccount() {
        return userAccount;
    }

    public LocalDateTime getExpireAt() {
        return expireAt;
    }

    public String getHashedCode() {
        return hashedCode;
    }

    public String getIpAddress() {
        return ipAddress;
    }
}
