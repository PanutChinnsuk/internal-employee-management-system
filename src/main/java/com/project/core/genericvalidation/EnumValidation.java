package com.project.core.genericvalidation;

import com.project.core.enumlist.*;

import java.util.EnumSet;

public final class EnumValidation {

    private EnumValidation() {

    }


    public static <T extends Enum<T>> boolean isGlobalEnumValid(final T value,
                                                                final EnumSet<T> allowValues) {
        return value != null && allowValues.contains(value);
    }




    public static final EnumSet<AccessLevel> allowedAccessLevel = EnumSet.of(
            AccessLevel.EMPLOYEE,
            AccessLevel.HR,
            AccessLevel.ADMIN
    );

    public static final EnumSet<Role> allowedRole = EnumSet.of(
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.HR,
            Role.ADMIN
    );

    public static final EnumSet<Gender> allowedGender = EnumSet.of(
            Gender.MALE,
            Gender.FEMALE

    );

    public static final EnumSet<EmploymentStatus> allowedEmploymentStatus = EnumSet.of(
            EmploymentStatus.ACTIVE,
            EmploymentStatus.ON_LEAVE,
            EmploymentStatus.TERMINATED

    );


    public static final EnumSet<DepartmentStatus> allowedDepartmentStatus = EnumSet.of(
            DepartmentStatus.ACTIVE,
            DepartmentStatus.ARCHIVED
    );

    public static final EnumSet<ContractType> allowedContractType = EnumSet.of(
            ContractType.INTERN,
            ContractType.FREELANCE,
            ContractType.FULL_TIME,
            ContractType.PART_TIME,
            ContractType.CONTRACTOR,
            ContractType.TEMPORARY,
            ContractType.PROBATION
    );

    public static final EnumSet<SalaryType> allowedSalaryType = EnumSet.of(
            SalaryType.HOURLY,
            SalaryType.MONTHLY
    );

    public static final EnumSet<ContractStatus> allowedContractStatus = EnumSet.of(
            ContractStatus.PENDING,
            ContractStatus.ACTIVE,
            ContractStatus.EXPIRED,
            ContractStatus.SUSPENDED,
            ContractStatus.TERMINATED
    );

}
