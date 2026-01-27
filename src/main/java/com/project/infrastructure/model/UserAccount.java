package com.project.infrastructure.model;

import com.project.core.enumlist.AccessLevel;
import com.project.core.ModelValidator;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.*;


@Entity
@DynamicUpdate
@Table(name = "user_accounts")
public class UserAccount implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false, unique = true)
    private Employee employee;

    @NotBlank
    @Column(name = "username", nullable = false, unique = true)
    @Size(min = 5, max = 100)
    private String userName;



    @NotBlank
    @Size(min = 3)
    @Column(name = "hashed_password", nullable = false)
    private String hashedPassword;


    @Column(name = "hashed_pin")
    private String hashedPin;

    @NotNull
    @Column(name = "access_level", nullable = false)
    @Enumerated(EnumType.STRING)
    private AccessLevel accessLevel = AccessLevel.EMPLOYEE;

    @NotNull
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;





    protected UserAccount() {

    }

    public UserAccount(Employee employee,
                       String userName,
                       String hashedPassword) {
        ModelValidator.validateEmployeeFields(employee);

        this.employee = employee;
        this.userName = userName;
        this.hashedPassword = hashedPassword;

    }


    public void changeEmployee(Employee employee) {
        ModelValidator.validateUserAccountFields(this);
        ModelValidator.validateEmployeeFields(employee);
        this.employee = employee;
    }

    public void changeUsername(String userName) {
        ModelValidator.validateUserAccountFields(this);
        this.userName = userName;
    }

    public void changeHashedPassword(String hashedPassword) {
        ModelValidator.validateUserAccountFields(this);
        this.hashedPassword = hashedPassword;
    }

    public void changeHashedPin(String hashedPin) {
        ModelValidator.validateUserAccountFields(this);
        this.hashedPin = hashedPin;
    }

    public void changeAccessLevel(AccessLevel accessLevel) {
        ModelValidator.validateUserAccountFields(this);
        this.accessLevel = accessLevel;
    }


    public void changeIsActive(Boolean isActive) {
        // ERROR HERE IF PUT OUT isActive == true check
        if (isActive == true) {ModelValidator.validateEmployeeFields(this.employee);}

        this.isActive = isActive;
    }

    public void changeLastLogin(LocalDateTime lastLogin) {
        ModelValidator.validateUserAccountFields(this);
        this.lastLogin = lastLogin;
    }




    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        List<String> test = new ArrayList<>();





        return List.of(() -> "ROLE_" + accessLevel);
    }



    @Override
    public String getPassword() {
        return "";
    }

    @Override
    public String getUsername() {
        return userName;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public Employee getEmployee() {
        return employee;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public String getHashedPin() {
        return hashedPin;
    }



}
