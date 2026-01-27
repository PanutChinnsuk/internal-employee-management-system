package com.project.api.request.attendance;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class AttendanceLeaderboardViewRequest {
    @NotNull
    @PositiveOrZero
    private Integer orderingAmount;

    public AttendanceLeaderboardViewRequest() {
        super();
    }

    public void setOrderingAmount(Integer orderingAmount) {
        this.orderingAmount = orderingAmount;
    }

    public Integer getOrderingAmount() {
        return orderingAmount;
    }
}
