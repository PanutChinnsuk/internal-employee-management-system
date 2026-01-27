package com.project.core.genericvalidation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public final class RangeValidation {

    private RangeValidation() {

    }


    public static void startDateNotAfterMaxDate(final LocalDate minStartDate,
                                         final LocalDate maxEndDate) {
        if (minStartDate.isAfter(maxEndDate)) {
            throw new IllegalArgumentException("Start date must be before" +
                    " end date.");
        }
    }

    public static void startDateNotAfterMaxDate(final LocalDateTime minStartDateTime,
                                         final LocalDateTime maxEndDateTime) {
        if (minStartDateTime.isAfter(maxEndDateTime)) {

            throw new IllegalArgumentException("Start date time must be before" +
                    " end date time.");
        }
    }

    public static void minNotGreaterThanMaxBigDecimal(final BigDecimal minBigDecimal,
                                               final BigDecimal maxBigDecimal) {
        if (minBigDecimal.compareTo(maxBigDecimal) > 0) {
            throw new IllegalArgumentException("Start decimal must be lesser than" +
                    " end decimal.");
        }
    }
}
