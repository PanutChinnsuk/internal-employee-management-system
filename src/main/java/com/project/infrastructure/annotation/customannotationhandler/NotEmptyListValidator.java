package com.project.infrastructure.annotation.customannotationhandler;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class NotEmptyListValidator implements ConstraintValidator<NotEmptyList, List<?>> {
    @Override
    public boolean isValid(List<?> list, ConstraintValidatorContext constraintValidatorContext) {
        return !list.isEmpty();
    }
}
