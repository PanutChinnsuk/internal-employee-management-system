package com.project.application.useraccount.service.implement;

import com.project.application.useraccount.UserAccountManager;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.application.useraccount.service.UserAccountViewerService;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.api.dto.useraccount.UserAccountPrivateReadOnlyDTO;
import com.project.core.enumlist.AccessLevel;
import com.project.api.dto.filter.UserAccountFilterDTO;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.repository.UserAccountRepository;
import com.project.infrastructure.specification.UserAccountSpecification;
import com.project.infrastructure.CollectionHelper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class UserAccountViewerServiceImpl implements UserAccountViewerService {
    private final GlobalLogger globalLogger;
    private final UserAccountRepository userAccountRepository;
    private final UserAccountSpecification userAccountSpecification;
    private final UserAccountFinderService userAccountFinderService;
    private final UserAccountManager userAccountManager;


    public UserAccountViewerServiceImpl(GlobalLogger globalLogger,
                                        UserAccountRepository userAccountRepository,
                                        UserAccountSpecification userAccountSpecification,
                                        UserAccountFinderService userAccountFinderService,
                                        UserAccountManager userAccountManager

                        ) {
        this.globalLogger = globalLogger;
        this.userAccountRepository = userAccountRepository;
        this.userAccountSpecification = userAccountSpecification;
        this.userAccountFinderService = userAccountFinderService;
        this.userAccountManager = userAccountManager;


    }







    private Page<UserAccountInternalReadOnlyDTO> specificationViewer(final Pageable pageable,
                                                                     final Specification<UserAccount> specification) {
        Page<UserAccount> result = specification == null
                ? userAccountRepository.findAll(pageable)
                : userAccountRepository.findAll(specification, pageable);

        CollectionHelper.validatePage(result);

        Page<UserAccountInternalReadOnlyDTO> found = userAccountManager.getDTO(result,
                UserAccountInternalReadOnlyDTO.class);


        globalLogger.globalLogSetPage(found);
        return found;
    }


    @Override
    public Page<UserAccountInternalReadOnlyDTO> userAccountViewer(final Pageable pageable,
                                                                  final UserAccountFilterDTO filter) {
        Long employeeId = filter.getEmployeeId();
        String userName = filter.getUserName();
        AccessLevel accessLevel = filter.getAccessLevel();
        Boolean isActive = filter.getIsActive();


        Specification<UserAccount> specification =
                userAccountSpecification.findByEmployeeId(employeeId)
                        .and(userAccountSpecification.findByUserName(userName))
                        .and(userAccountSpecification.findByAccessLevel(accessLevel))
                        .and(userAccountSpecification.findByActiveStatus(isActive));

        return specificationViewer(pageable, specification);

    }

    @Override
    public Page<UserAccountInternalReadOnlyDTO> viewAllUserAccount(final Pageable pageable) {
        return specificationViewer(pageable, null);
    }

    @Override
    @Cacheable(value = "userAccounts", key = "#userAccountId",
            sync = true)
    public UserAccountInternalReadOnlyDTO viewUserAccountByUserAccountId(final Long userAccountId) {
        UserAccount userAccount = userAccountFinderService.quickGetUserAccount(userAccountId);

        UserAccountInternalReadOnlyDTO found = userAccountManager.getDTO(userAccount,
                UserAccountInternalReadOnlyDTO.class);

        
        globalLogger.globalLog("Get user account by id: " + userAccountId + ".",
                null, false);
        return found;
    }

    @Override
    @Cacheable(value = "currentLoggedsUserAccount",
            key = "#currentAccountId", sync = true)
    public UserAccountPrivateReadOnlyDTO viewCurrentLoggedUserAccount(final Long currentAccountId) {
        globalLogger.globalLog("Get logged user account.",
                null, false);
        return userAccountManager.getDTO(
                userAccountFinderService
                        .quickGetUserAccount(currentAccountId),
                UserAccountPrivateReadOnlyDTO.class
        );
    }

}
