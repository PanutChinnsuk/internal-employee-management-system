package com.project.infrastructure.annotation.customannotation.constraintvalidator;

import com.project.infrastructure.annotation.customannotationhandler.NotEmptyListValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.PARAMETER)
@Constraint(validatedBy = NotEmptyListValidator.class)
public @interface NotEmptyList {
    String message() default "List must not be empty.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
