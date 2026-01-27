package com.project.application.service;


import com.project.api.request.useraccount.*;
import com.project.application.system.CurrentUserService;
import com.project.infrastructure.StreamMapper;
import com.project.application.useraccount.service.*;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.infrastructure.annotation.customannotation.serviceoperation.UserAccountWriteOperation;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.api.dto.useraccount.UserAccountPrivateReadOnlyDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Service
public class UserAccountService {
    private final UserAccountCreateService userAccountCreateService;
    private final UserAccountDeleteService userAccountDeleteService;
    private final UserAccountStatusService userAccountStatusService;
    private final UserAccountUpdateService userAccountUpdateService;
    private final UserAccountViewerService userAccountViewerService;
    private final CurrentUserService currentUserService;


    public UserAccountService(UserAccountCreateService userAccountCreateService,
                              UserAccountDeleteService userAccountDeleteService,
                              UserAccountStatusService userAccountStatusService,
                              UserAccountUpdateService userAccountUpdateService,
                              UserAccountViewerService userAccountViewerService,
                              CurrentUserService currentUserService) {
        this.userAccountCreateService = userAccountCreateService;
        this.userAccountDeleteService = userAccountDeleteService;
        this.userAccountStatusService = userAccountStatusService;
        this.userAccountUpdateService = userAccountUpdateService;
        this.userAccountViewerService = userAccountViewerService;
        this.currentUserService = currentUserService;
    }




    @Transactional(readOnly = true)
    @Cacheable(value = "userAccountList",
            key = "#userAccountViewerRequest.userAccountFilterDTO +" +
                    " '-' + (#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize +" +
                    " '-' + #pageable.sort.toString() : 'UNPAGED')",
            sync = true)
    public Page<UserAccountInternalReadOnlyDTO> userAccountViewer(final Pageable pageable,
                                                                  final UserAccountViewerRequest userAccountViewerRequest) {
        return userAccountViewerService.userAccountViewer(
                pageable,
                userAccountViewerRequest.getUserAccountFilterDTO()
        );
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "allUserAccounts", key = "#pageable.isPaged() ? #pageable.pageNumber +" +
            " '-' + #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED'",
            sync = true)
    public Page<UserAccountInternalReadOnlyDTO> viewAllUserAccount(final Pageable pageable) {
        return userAccountViewerService.viewAllUserAccount(pageable);
    }


    @Transactional(readOnly = true)
    public UserAccountPrivateReadOnlyDTO viewCurrentLoggedUserAccount() {
        return userAccountViewerService.viewCurrentLoggedUserAccount(
                currentUserService.getCurrentUserAccountId()
        );
    }



    @Transactional(readOnly = true)
    @BulkOperationLimit
    public List<UserAccountInternalReadOnlyDTO> viewUserAccountByUserAccountId(final List<UserAccountIdRequest> userAccountIdRequests) {
        Function<UserAccountIdRequest, UserAccountInternalReadOnlyDTO> f = r ->
                userAccountViewerService.viewUserAccountByUserAccountId(r.getUserAccountId());

        return StreamMapper.map(userAccountIdRequests, f);
    }


    @UserAccountWriteOperation
    public List<UserAccountInternalReadOnlyDTO> createUserAccount(final List<CreateUserAccountRequest> createUserAccountRequests) {

        Function<CreateUserAccountRequest, UserAccountInternalReadOnlyDTO> f = r ->
                userAccountCreateService
                        .createUserAccount(r.getUserAccountCreateDTO());

        return StreamMapper.map(createUserAccountRequests, f);
    }

    @UserAccountWriteOperation
    public List<UserAccountInternalReadOnlyDTO> deleteUserAccount(final List<UserAccountIdRequest> userAccountIdRequests) {

        Function<UserAccountIdRequest, UserAccountInternalReadOnlyDTO> f = r ->
                userAccountDeleteService.deleteUserAccount(r
                        .getUserAccountId());

        return StreamMapper.map(userAccountIdRequests, f);
    }





    @UserAccountWriteOperation
    public List<UserAccountInternalReadOnlyDTO> setUserAccountActiveStatus(final List<SetUserAccountActiveStatusRequest>
                                                                           setUserAccountActiveStatusRequests) {

        Function<SetUserAccountActiveStatusRequest, UserAccountInternalReadOnlyDTO> f = r ->
                userAccountStatusService
                        .setUserAccountActiveStatus(r.getUserAccountId(),
                                r.getActiveStatus());

        return StreamMapper.map(setUserAccountActiveStatusRequests, f);
    }

    @UserAccountWriteOperation
    public List<Map<String, Object>> updateUserAccountUserName(final List<UpdateUserAccountUserNameRequest>
                                                                              updateUserAccountUserNameRequests) {
        Function<UpdateUserAccountUserNameRequest, Map<String, Object>> f = r ->
                userAccountUpdateService
                        .updateUserAccountUserName(r.getUserAccountId(),
                                r.getNewUserName());

        return StreamMapper.map(updateUserAccountUserNameRequests, f);
    }

    @UserAccountWriteOperation
    public Map<String, Object> updateUserAccountPassword(final UpdateUserAccountPasswordRequest
                                                                       updateUserAccountPasswordRequest) {
       return userAccountUpdateService.updateUserAccountPassword(
                updateUserAccountPasswordRequest.getUserAccountPasswordUpdateDTO()
       );
    }

    @UserAccountWriteOperation
    public List<Map<String, Object>> forcedUpdateUserAccountPassword(final List<ForcedUpdateUserAccountPasswordRequest>
                                                                       forcedUpdateUserAccountPasswordRequests) {
        Function<ForcedUpdateUserAccountPasswordRequest, Map<String, Object>> f = r ->
                userAccountUpdateService
                        .forcedUpdateUserAccountPassword(r.getUserAccountId(),
                                r.getForcedPassword());

        return StreamMapper.map(forcedUpdateUserAccountPasswordRequests, f);
    }

    @UserAccountWriteOperation
    public List<Map<String, Object>> updateUserAccountAccessLevel(final List<UpdateUserAccountAccessLevelRequest>
                                                                             updateUserAccountAccessLevelRequests) {
        Function<UpdateUserAccountAccessLevelRequest, Map<String, Object>> f = r ->
                userAccountUpdateService
                        .updateUserAccountAccessLevel(r.getUserAccountId(),
                                r.getAccessLevel());

        return StreamMapper.map(updateUserAccountAccessLevelRequests, f);
    }


    @UserAccountWriteOperation
    public Map<String, Object> setUserAccountPin(final SetUserAccountPinRequest
                                                       setUserAccountPinRequest) {
        return userAccountUpdateService.setUserAccountPin(setUserAccountPinRequest
                .getUserAccountPinCreateDTO());
    }

    @UserAccountWriteOperation
    public Map<String, Object> updateUserAccountPin(final UpdateUserAccountPinRequest
                                                               updateUserAccountPinRequest) {
        return userAccountUpdateService.updateUserAccountPin(updateUserAccountPinRequest
                .getUserAccountPinUpdateDTO());
    }

    @UserAccountWriteOperation
    public List<Map<String, Object>> forcedRemoveUserAccountPin(final List<UserAccountIdRequest>
                                                                  userAccountIdRequests) {
        Function<UserAccountIdRequest, Map<String, Object>> f = r ->
                userAccountUpdateService.forcedRemoveUserAccountPin(r.getUserAccountId());

        return StreamMapper.map(userAccountIdRequests, f);
    }

}
