package com.project.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;

@Entity
@Table(name = "pin_sessions")
@Immutable
public class PinSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pin_id")
    private Long pinId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private UserAccount userAccount;

    @NotBlank
    @Column(name = "ip_address", nullable = false, updatable = false)
    private String ipAddress;

    @NotNull
    @Column(name = "expire_at", nullable = false, updatable = false)
    private LocalDateTime expireAt;

    protected PinSession() {

    }

    public PinSession(UserAccount userAccount,
                      String ipAddress,
                      LocalDateTime expireAt) {
        this.userAccount = userAccount;
        this.ipAddress = ipAddress;
        this.expireAt = expireAt;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Fields are immutable.");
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

    public Long getPinId() {
        return pinId;
    }
}
