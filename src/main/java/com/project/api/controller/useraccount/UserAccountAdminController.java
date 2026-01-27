package com.project.api.controller.useraccount;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.api.request.useraccount.UpdateUserAccountAccessLevelRequest;
import com.project.api.request.useraccount.UserAccountIdRequest;
import com.project.application.service.UserAccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/userAccountAdmin")
@PreAuthorize("hasRole('ADMIN')")
@Validated
public class UserAccountAdminController {
    private final UserAccountService userAccountService;

    public UserAccountAdminController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @PutMapping("/updateAccessLevel")
    public ResponseEntity<List<Map<String, Object>>> updateUserAccountAccessLevel(@RequestBody @NotEmptyList List<@Valid UpdateUserAccountAccessLevelRequest>
                                                                                          updateUserAccountAccessLevelRequests) {
        return ResponseEntity
                .ok(userAccountService.updateUserAccountAccessLevel(
                        updateUserAccountAccessLevelRequests));
    }

    @PutMapping("/forceRemovePin")
    public ResponseEntity<List<Map<String, Object>>> forcedRemoveUserAccountPin(@RequestBody List<@Valid UserAccountIdRequest>
                                                                          userAccountIdRequests) {
        return ResponseEntity.ok(userAccountService.forcedRemoveUserAccountPin(userAccountIdRequests));
    }


    @PostMapping("/delete")
    public ResponseEntity<List<UserAccountInternalReadOnlyDTO>> viewCurrentLoggedUserAccount(@Valid @RequestBody @NotEmptyList List<UserAccountIdRequest>
                                                                               userAccountIdRequests) {
        return ResponseEntity
                .ok(userAccountService.deleteUserAccount(
                        userAccountIdRequests));
    }






}
