package com.project.core;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public final class AppUtils {

    private AppUtils() {

    }


    public static Long safeParseLong(String possiblyLong) {
        try {
            return Long.parseLong(possiblyLong);
        }catch (NumberFormatException e) {
            return 0L;
        }
    }




    public static LocalDate getEffectiveDate(final LocalDate given,
                                      final LocalDate fallBack) {
        return given == null ? fallBack : given;
    }

    public static LocalDateTime getEffectiveDate(final LocalDateTime given,
                                          final LocalDateTime fallBack) {
        return given == null ? fallBack : given;
    }















}
