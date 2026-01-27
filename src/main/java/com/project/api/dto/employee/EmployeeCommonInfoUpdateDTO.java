package com.project.api.dto.employee;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import com.project.core.enumlist.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;


public class EmployeeCommonInfoUpdateDTO {





    @Email
    @Size(min = 3, max = 100)
    @NotBlankIfPresent
    private String email;


    @Size(min = 3, max = 20)
    @NotBlankIfPresent
    private String phone;


    @Size(min = 3, max = 100)
    @NotBlankIfPresent
    private String address;


    private Gender gender;


    private LocalDate dateOfBirth;








    public EmployeeCommonInfoUpdateDTO() {
        super();
    }






    public void setAddress(String address) {
        this.address = address;
    }




    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }



    public void setEmail(String email) {
        this.email = email;
    }




    public void setGender(Gender gender) {
        this.gender = gender;
    }








    public void setPhone(String phone) {
        this.phone = phone;
    }





    public Gender getGender() {
        return gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }


    public String getAddress() {
        return address;
    }


    public String getEmail() {
        return email;
    }





    public String getPhone() {
        return phone;
    }




}
