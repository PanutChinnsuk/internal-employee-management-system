package com.project.api.controller.usersession;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.usersession.UserSessionInternalReadOnlyDTO;
import com.project.api.request.usersession.UserSessionIdRequest;
import com.project.api.request.usersession.UserSessionViewerRequest;
import com.project.application.service.UserSessionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/userSessionAdmin")
@Validated
public class UserSessionAdminController {
    private final UserSessionService userSessionService;

    public UserSessionAdminController(UserSessionService userSessionService) {
        this.userSessionService = userSessionService;
    }


    @GetMapping("/viewAll")
    public ResponseEntity<Page<UserSessionInternalReadOnlyDTO>> viewAllUserSession(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(userSessionService.viewAllUserSession(pageable));
    }

    @PostMapping("/viewByFilter")
    public ResponseEntity<Page<UserSessionInternalReadOnlyDTO>> userSessionViewer(@PageableDefault Pageable pageable,
                                                                                   @Valid @RequestBody UserSessionViewerRequest
                                                                                   userSessionViewerRequest) {
        return ResponseEntity.ok(userSessionService.userSessionViewer(pageable,
                userSessionViewerRequest));
    }

    @PostMapping("/viewById")
    public ResponseEntity<List<UserSessionInternalReadOnlyDTO>> viewBySessionId(@RequestBody @NotEmptyList List<@Valid UserSessionIdRequest>
                                                                        userSessionIdRequests) {
        return ResponseEntity.ok(userSessionService.viewBySessionId(userSessionIdRequests));
    }

    @PostMapping("/delete")
    public ResponseEntity<List<String>> deleteUserSession(@RequestBody @NotEmptyList List<@Valid UserSessionIdRequest>
                                               userSessionIdRequests) {
        return ResponseEntity.ok(userSessionService.deleteUserSession(userSessionIdRequests));
    }


}
