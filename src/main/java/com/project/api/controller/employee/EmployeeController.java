package com.project.api.controller.employee;

import com.project.api.dto.employee.EmployeePrivateReadOnlyDTO;
import com.project.api.request.employee.UpdateEmployeeInfoRequest;
import com.project.application.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
@PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/me")
    public ResponseEntity<EmployeePrivateReadOnlyDTO> viewCurrentLoggedEmployee() {
        return ResponseEntity.ok(employeeService.viewCurrentLoggedEmployee());
    }

    @GetMapping("/myManager")
    public ResponseEntity<EmployeePrivateReadOnlyDTO> viewCurrentManagerOfLoggedEmployee() {
        return ResponseEntity.ok(employeeService.viewCurrentManagerOfLoggedEmployee());
    }

    @PutMapping("/update")
    public ResponseEntity<EmployeePrivateReadOnlyDTO> updateEmployeeInfo(@Valid @RequestBody UpdateEmployeeInfoRequest
                                                  updateEmployeeInfoRequest) {
        return ResponseEntity
                .ok(employeeService.updateEmployeeInfo(updateEmployeeInfoRequest));
    }
}
