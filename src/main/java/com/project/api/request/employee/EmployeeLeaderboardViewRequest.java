package com.project.api.request.employee;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class EmployeeLeaderboardViewRequest {
    @NotNull
    @PositiveOrZero
    private Integer orderingAmount;

    public EmployeeLeaderboardViewRequest() {
        super();
    }

    public void setOrderingAmount(Integer orderingAmount) {
        this.orderingAmount = orderingAmount;
    }

    public Integer getOrderingAmount() {
        return orderingAmount;
    }
}
