package com.project.api.dto.filter;

import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDateTime;
import java.util.Objects;

public class UserSessionFilterDTO {

    @PositiveOrZero
    private Long userAccountId;

    private LocalDateTime expireAtMin;
    private LocalDateTime expireAtMax;

    public UserSessionFilterDTO() {
        super();
    }

    public void setExpireAtMin(LocalDateTime expireAtMin) {
        this.expireAtMin = expireAtMin;
    }

    public void setExpireAtMax(LocalDateTime expireAtMax) {
        this.expireAtMax = expireAtMax;
    }

    public void setUserAccountId(Long userAccountId) {
        this.userAccountId = userAccountId;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }

    public LocalDateTime getExpireAtMax() {
        return expireAtMax;
    }

    public LocalDateTime getExpireAtMin() {
        return expireAtMin;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserSessionFilterDTO that = (UserSessionFilterDTO) o;
        return Objects.equals(userAccountId, that.userAccountId) &&
                Objects.equals(expireAtMin, that.expireAtMin) &&
                Objects.equals(expireAtMax, that.expireAtMax);

    }

    @Override
    public int hashCode() {
        return Objects.hash(
                userAccountId,
                expireAtMin,
                expireAtMax
        );
    }
}
