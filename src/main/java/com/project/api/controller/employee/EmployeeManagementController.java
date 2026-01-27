package com.project.api.controller.employee;

import com.project.api.request.employee.*;
import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.application.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employeeManagement")
@PreAuthorize("hasAnyRole('ADMIN','HR')")
@Validated
public class EmployeeManagementController {
    private final EmployeeService employeeService;

    public EmployeeManagementController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @PostMapping("/viewByFilter")
    public ResponseEntity<Page<EmployeeInternalReadOnlyDTO>> employeeViewer(@PageableDefault Pageable pageable,
                                                                            @Valid @RequestBody EmployeeViewerRequest
                                                                    employeeViewerRequest) {
        return ResponseEntity.ok(employeeService.employeeViewer(pageable,
                employeeViewerRequest
        ));
    }

    @GetMapping("/viewAll")
    public ResponseEntity<Page<EmployeeInternalReadOnlyDTO>> viewAllEmployee(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(employeeService.viewAllEmployee(pageable));
    }

    @PostMapping("/viewById")
    public ResponseEntity<List<EmployeeInternalReadOnlyDTO>> viewEmployeeById(@RequestBody @NotEmptyList List<@Valid EmployeeIdRequest>
                                                            employeeIdRequests) {
        return ResponseEntity.ok(employeeService.viewEmployeeById(
                employeeIdRequests
        ));
    }

    @PostMapping("/viewTopSalary")
    public ResponseEntity<Map<String, Map<String, Object>>> viewEmployeeByTopSalary(@Valid @RequestBody EmployeeLeaderboardViewRequest
                                                               employeeLeaderboardViewRequest) {
        return ResponseEntity.ok(employeeService.viewEmployeeByTopSalary(
                employeeLeaderboardViewRequest
        ));
    }

    @PostMapping("/viewBottomSalary")
    public ResponseEntity<Map<String, Map<String, Object>>> viewEmployeeByBottomSalary(@Valid @RequestBody EmployeeLeaderboardViewRequest
                                                                                            employeeLeaderboardViewRequest) {
        return ResponseEntity.ok(employeeService.viewEmployeeByBottomSalary(
                employeeLeaderboardViewRequest
        ));
    }

    @PostMapping("/create")
    public ResponseEntity<List<EmployeeInternalReadOnlyDTO>> createEmployee(@RequestBody @NotEmptyList List<@Valid CreateEmployeeRequest>
                                                                                               createEmployeeRequests) {
        return ResponseEntity.ok(employeeService.createEmployee(
                createEmployeeRequests
        ));
    }


    @PutMapping("/terminate")
    public ResponseEntity<List<EmployeeInternalReadOnlyDTO>> terminateEmployee(@RequestBody @NotEmptyList List<@Valid EmployeeIdRequest>
                                                                            employeeIdRequests) {
        return ResponseEntity.ok(employeeService.terminateEmployee(
                employeeIdRequests
        ));
    }

    @PutMapping("/unterminate")
    public ResponseEntity<List<EmployeeInternalReadOnlyDTO>> unterminateEmployee(@RequestBody @NotEmptyList List<@Valid EmployeeIdRequest>
                                                                               employeeIdRequests) {
        return ResponseEntity.ok(employeeService.unterminateEmployee(
                employeeIdRequests
        ));
    }

    @PutMapping("/updateRole")
    public ResponseEntity<List<Map<String, Object>>> updateEmployeeRole(@RequestBody @NotEmptyList List<@Valid UpdateEmployeeRoleRequest>
                                                                                 updateEmployeeRoleRequests) {
        return ResponseEntity.ok(employeeService.updateEmployeeRole(
                updateEmployeeRoleRequests
        ));
    }

    @PutMapping("/updateHireDate")
    public ResponseEntity<List<Map<String, Object>>> intentionalUpdateEmployeeHireDate(@RequestBody @NotEmptyList List<@Valid IntentionalUpdateEmployeeHireDateRequest>
                                                                                intentionalUpdateEmployeeHireDateRequests) {
        return ResponseEntity.ok(employeeService.intentionalUpdateEmployeeHireDate(
                intentionalUpdateEmployeeHireDateRequests
        ));
    }

    @PutMapping("/updateManager")
    public ResponseEntity<List<Map<String, Object>>> updateEmployeeManager(@RequestBody @NotEmptyList List<@Valid UpdateEmployeeManagerRequest>
                                                                                               updateEmployeeManagerRequests) {
        return ResponseEntity.ok(employeeService.updateEmployeeManager(
                updateEmployeeManagerRequests
        ));
    }

    @PutMapping("/updateDepartment")
    public ResponseEntity<List<Map<String, Object>>> updateEmployeeDepartment(@RequestBody @NotEmptyList List<@Valid UpdateEmployeeDepartmentRequest>
                                                                                   updateEmployeeDepartmentRequests) {
        return ResponseEntity.ok(employeeService.updateEmployeeDepartment(
                updateEmployeeDepartmentRequests
        ));
    }

    @PutMapping("/unassignManager")
    public ResponseEntity<List<Map<String, Object>>> unassignEmployeeManager(@RequestBody @NotEmptyList List<@Valid EmployeeIdRequest>
                                                                                      employeeIdRequests) {
        return ResponseEntity.ok(employeeService.unassignEmployeeManager(
                employeeIdRequests
        ));
    }

    @PutMapping("/unassignDepartment")
    public ResponseEntity<List<Map<String, Object>>> unassignEmployeeDepartment(@RequestBody @NotEmptyList List<@Valid EmployeeIdRequest>
                                                                                     employeeIdRequests) {
        return ResponseEntity.ok(employeeService.unassignEmployeeDepartment(
                employeeIdRequests
        ));
    }

    @PutMapping("/updateProfileUrl")
    public ResponseEntity<List<Map<String, Object>>> updateEmployeeProfilePhotoUrl(@RequestBody @NotEmptyList List<@Valid UpdateEmployeeProfilePhotoUrlRequest>
                                                                                        updateEmployeeProfilePhotoUrlRequests) {
        return ResponseEntity.ok(employeeService.updateEmployeeProfilePhotoUrl(
                updateEmployeeProfilePhotoUrlRequests
        ));
    }

    @PutMapping("/updateSalary")
    public ResponseEntity<List<Map<String, Object>>> updateEmployeeSalary(@RequestBody @NotEmptyList List<@Valid UpdateEmployeeSalaryRequest>
                                                                                           updateEmployeeSalaryRequests) {
        return ResponseEntity.ok(employeeService.updateEmployeeSalary(
                updateEmployeeSalaryRequests
        ));
    }

    @PutMapping("/updateStatus")
    public ResponseEntity<List<Map<String, Object>>> updateEmployeeEmploymentStatus(@RequestBody @NotEmptyList List<@Valid UpdateEmployeeEmploymentStatusRequest>
                                                                                  updateEmployeeEmploymentStatusRequests) {
        return ResponseEntity.ok(employeeService.updateEmployeeEmploymentStatus(
                updateEmployeeEmploymentStatusRequests
        ));
    }

    @PutMapping("/update")
    public ResponseEntity<List<EmployeeInternalReadOnlyDTO>> updateEmployeeInternalInfo(@RequestBody @NotEmptyList List<@Valid UpdateEmployeeInternalInfoRequest>
                                                                                  updateEmployeeInternalInfoRequests) {
        return ResponseEntity.ok(employeeService.updateEmployeeInternalInfo(
                updateEmployeeInternalInfoRequests
        ));
    }






}
