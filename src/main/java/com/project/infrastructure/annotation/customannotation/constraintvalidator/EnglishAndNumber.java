package com.project.infrastructure.annotation.customannotation.constraintvalidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.ReportAsSingleViolation;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = {})
@ReportAsSingleViolation
@NotBlank
@Pattern(
        regexp = "^[A-Za-z0-9]+$"
)
public @interface EnglishAndNumber {
    String message() default "Only English letters and numbers are allowed";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
