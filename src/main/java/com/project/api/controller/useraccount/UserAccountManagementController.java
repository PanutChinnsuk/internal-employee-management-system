package com.project.api.controller.useraccount;

import com.project.api.request.useraccount.*;
import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.application.service.UserAccountService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/userAccountManagement")
@PreAuthorize("hasAnyRole('ADMIN','HR')")
@Validated
public class UserAccountManagementController {
    private final UserAccountService userAccountService;

    public UserAccountManagementController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }


    @PostMapping("/viewByFilter")
    public ResponseEntity<Page<UserAccountInternalReadOnlyDTO>> userAccountViewer(@PageableDefault Pageable pageable,
                                                                                  @Valid @RequestBody UserAccountViewerRequest
                                                                               userAccountViewerRequest) {
        return ResponseEntity
                .ok(userAccountService.userAccountViewer(
                        pageable,
                        userAccountViewerRequest));
    }

    @GetMapping("/viewAll")
    public ResponseEntity<Page<UserAccountInternalReadOnlyDTO>> viewAllUserAccount(@PageableDefault Pageable pageable) {
        return ResponseEntity
                .ok(userAccountService.viewAllUserAccount(
                        pageable));
    }

    @PostMapping("/viewById")
    public ResponseEntity<List<UserAccountInternalReadOnlyDTO>> viewUserAccountByUserAccountId(@RequestBody @NotEmptyList List<@Valid UserAccountIdRequest>
                                                                                             userAccountIdRequests) {
        return ResponseEntity
                .ok(userAccountService.viewUserAccountByUserAccountId(
                        userAccountIdRequests));
    }

    @PostMapping("/create")
    public ResponseEntity<List<UserAccountInternalReadOnlyDTO>> createUserAccount(@RequestBody @NotEmptyList List<@Valid CreateUserAccountRequest>
                                                                                             createUserAccountRequests) {
        return ResponseEntity
                .ok(userAccountService.createUserAccount(
                        createUserAccountRequests));
    }

    @PutMapping("/setStatus")
    public ResponseEntity<List<UserAccountInternalReadOnlyDTO>> setUserAccountActiveStatus(@RequestBody @NotEmptyList List<@Valid SetUserAccountActiveStatusRequest>
                                                                                  setUserAccountActiveStatusRequests) {
        return ResponseEntity
                .ok(userAccountService.setUserAccountActiveStatus(
                        setUserAccountActiveStatusRequests));
    }


    @PutMapping("/updateUserName")
    public ResponseEntity<List<Map<String, Object>>> updateUserAccountUserName(@RequestBody @NotEmptyList List<@Valid UpdateUserAccountUserNameRequest>
                                                                                           updateUserAccountUserNameRequests) {
        return ResponseEntity
                .ok(userAccountService.updateUserAccountUserName(
                        updateUserAccountUserNameRequests));
    }

    @PutMapping("/forceUpdatePassword")
    public ResponseEntity<List<Map<String, Object>>> forcedUpdateUserAccountPassword(@RequestBody @NotEmptyList List<@Valid ForcedUpdateUserAccountPasswordRequest>
                                                                                       forcedUpdateUserAccountPasswordRequests) {
        return ResponseEntity
                .ok(userAccountService.forcedUpdateUserAccountPassword(
                        forcedUpdateUserAccountPasswordRequests));
    }




}
