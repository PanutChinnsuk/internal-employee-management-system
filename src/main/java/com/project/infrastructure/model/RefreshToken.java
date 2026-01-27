package com.project.infrastructure.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.Immutable;


import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "refresh_tokens")
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private UserAccount userAccount;

    @NotBlank
    @Column(name = "token", nullable = false, updatable = false, length = 512)
    private String token;

    @NotNull
    @Column(name = "expire_at", nullable = false, updatable = false)
    private LocalDateTime expireAt;

    @NotNull
    @Column(name = "session_id", nullable = false, updatable = false)
    private Long sessionId;

    @NotBlank
    @Column(name = "ip_address", nullable = false, updatable = false)
    private String ipAddress;


    protected RefreshToken() {

    }

    public RefreshToken(UserAccount userAccount,
                        String token,
                        LocalDateTime expireAt,
                        Long sessionId,
                        String ipAddress) {
        this.userAccount = userAccount;
        this.token = token;
        this.expireAt = expireAt;
        this.sessionId = sessionId;
        this.ipAddress = ipAddress;
    }


    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Fields are immutable.");
    }


    public Long getId() {
        return id;
    }

    public LocalDateTime getExpireAt() {
        return expireAt;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getToken() {
        return token;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }
}
