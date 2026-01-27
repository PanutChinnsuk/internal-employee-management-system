package com.project.api.controller.useraccount;

import com.project.api.dto.useraccount.UserAccountPrivateReadOnlyDTO;
import com.project.api.request.useraccount.SetUserAccountPinRequest;
import com.project.api.request.useraccount.UpdateUserAccountPasswordRequest;
import com.project.api.request.useraccount.UpdateUserAccountPinRequest;
import com.project.application.service.UserAccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/userAccount")
@PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
public class UserAccountController {
    private final UserAccountService userAccountService;

    public UserAccountController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }


    @GetMapping("/myUserAccount")
    public ResponseEntity<UserAccountPrivateReadOnlyDTO> viewCurrentLoggedUserAccount() {
        return ResponseEntity
                .ok(userAccountService.viewCurrentLoggedUserAccount());
    }

    @PutMapping("/updatePassword")
    public ResponseEntity<Map<String, Object>> updateUserAccountPassword(@Valid @RequestBody UpdateUserAccountPasswordRequest
                                                 updateUserAccountPasswordRequest) {
        return ResponseEntity.ok(
                userAccountService.updateUserAccountPassword(
                        updateUserAccountPasswordRequest));
    }

    @PutMapping("/setPin")
    public ResponseEntity<Map<String, Object>> setUserAccountPin(@Valid @RequestBody SetUserAccountPinRequest
                                                                                        setUserAccountPinRequest) {
        return ResponseEntity.ok(userAccountService.setUserAccountPin(setUserAccountPinRequest));
    }

    @PutMapping("/updatePin")
    public ResponseEntity<Map<String, Object>> updateUserAccountPin(@Valid @RequestBody UpdateUserAccountPinRequest
                                                                         updateUserAccountPinRequest) {
        return ResponseEntity.ok(userAccountService.updateUserAccountPin(updateUserAccountPinRequest));
    }
}
