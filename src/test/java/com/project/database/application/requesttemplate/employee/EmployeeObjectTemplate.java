package com.project.database.application.requesttemplate.employee;

import com.project.api.dto.employee.*;
import com.project.core.enumlist.ContractType;
import com.project.core.enumlist.Gender;
import com.project.core.enumlist.SalaryType;
import com.project.infrastructure.model.Employee;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class EmployeeObjectTemplate {
    private EmployeeObjectTemplate() {

    }


    public static final Employee getEmployee() {
        Employee employee = Employee.builder()
                .firstName("Arineth")
                .lastName("Valecourt")
                .email("arineth.valecourt@novacore.io")
                .phone("+66-81-742-9931")
                .address("88 Nova Crescent, Luminary District, Bangkok")
                .gender(Gender.MALE)
                .dateOfBirth(LocalDate.of(1996, 3, 18))
                .nationalId("TH-96-0318-AVC-8821")
                .jobTitle("Platform Reliability Engineer")
                .employmentType(ContractType.FULL_TIME)
                .hireDate(LocalDate.of(2021, 6, 14))
                .salary(new BigDecimal("84500.00"))
                .salaryType(SalaryType.MONTHLY)
                .bankAccountNumber("SCB-104-778921-3")
                .taxIdNumber("TX-TH-962183774")
                .profilePhotoUrl("https://cdn.novacore.io/profiles/arineth-valecourt.png")
                .build();

        return employee;
    }

    public static final EmployeeCreateDTO getEmployeeCreateDTO() {
        EmployeeCreateDTO dto = new EmployeeCreateDTO();
        dto.setFirstName("Arthit");
        dto.setLastName("Sombatsiri");
        dto.setEmail("arthit.sombatsiri@company.internal");
        dto.setPhone("+66-92-781-4459");
        dto.setAddress("assAddrr");

        dto.setGender(Gender.MALE);
        dto.setDateOfBirth(LocalDate.of(1989, 11, 3));
        dto.setNationalId("1103702459184");

        dto.setJobTitle("wot 8");
        dto.setEmploymentType(ContractType.FULL_TIME);
        dto.setHireDate(LocalDate.of(2021, 7, 15));

        dto.setManagerId(42L);
        dto.setDepartmentId(7L);

        dto.setSalary(new BigDecimal("98250.75"));
        dto.setSalaryType(SalaryType.MONTHLY);

        dto.setBankAccountNumber("014-9-77821-3");
        dto.setTaxIdNumber("TAX-TH-88917742");

        dto.setProfilePhotoUrl("ass.jpg");

        return dto;
    }

    public static final EmployeeCommonInfoUpdateDTO getCommonInfoUpdateDTO() {
        EmployeeCommonInfoUpdateDTO dto = new EmployeeCommonInfoUpdateDTO();
        dto.setAddress("nAddr");
        dto.setEmail("nEmail");
        dto.setGender(Gender.FEMALE);

        return dto;
    }

    public static final EmployeeInternalInfoUpdateDTO getInternalInfoUpdateDTO() {
        EmployeeInternalInfoUpdateDTO dto = new EmployeeInternalInfoUpdateDTO();
        dto.setNationalId("9359099520952");
        dto.setFirstName("nFname");

        return dto;
    }


    public static final EmployeeInternalReadOnlyDTO getEmployeeInternalDTO() {
        return new EmployeeInternalReadOnlyDTO();
    }

    public static final EmployeePrivateReadOnlyDTO getEmployeePrivateDTO() {
        return new EmployeePrivateReadOnlyDTO();
    }




}
