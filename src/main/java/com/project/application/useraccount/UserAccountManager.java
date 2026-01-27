package com.project.application.useraccount;

import com.project.infrastructure.service.EntityMapperService;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.repository.UserAccountRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Consumer;

@Service
public class UserAccountManager {

    private final UserAccountRepository userAccountRepository;
    private final GlobalLogger globalLogger;
    private final EntityMapperService entityMapperService;




    public UserAccountManager(UserAccountRepository userAccountRepository,
                              GlobalLogger globalLogger,
                              EntityMapperService entityMapperService
                        ) {
        this.userAccountRepository = userAccountRepository;
        this.globalLogger = globalLogger;
        this.entityMapperService = entityMapperService;


    }

    public UserAccountInternalReadOnlyDTO saveAndGetDTO(final UserAccount userAccount,
                               final String logMessage) {
        UserAccountInternalReadOnlyDTO saved = entityMapperService
                .globalMapper(userAccountRepository.save(userAccount),
                        UserAccountInternalReadOnlyDTO.class);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, saved, false);
        }
        return saved;
    }




    public <T> T getDTO(final UserAccount userAccount,
                        final Class<T> dtoClass) {
        return entityMapperService.globalMapper(userAccount, dtoClass);
    }


    public <T> Page<T> getDTO(final Page<UserAccount> page,
                              final Class<T> dtoClass) {
        return page.map(ua -> entityMapperService.globalMapper(
                ua, dtoClass
        ));
    }



    public void deleteAndLog(final UserAccount userAccount,
                             final String logMessage,
                             final UserAccountInternalReadOnlyDTO optionalDTO) {
        userAccountRepository.delete(userAccount);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, optionalDTO, false);
        }

    }


    public <V> Map<String, Object> executeUserAccountUpdate(final UserAccount userAccount,
                                                             final V value,
                                                             final Consumer<UserAccount> updatedField,
                                                             final String fieldName) {
        Object logValue = value;

        Set<String> protect = Set.of("password", "pin");

        boolean isHide = protect.contains(fieldName.toLowerCase());
        if (isHide) {
            logValue = "[PROTECTED]";
        }

        updatedField.accept(userAccount);
        userAccountRepository.save(userAccount);

        String logMessage = "Updated user account id " + userAccount.getUserId() +
                " " + fieldName + ": " + logValue + ".";

        return globalLogger.logAndReturnUpdatedMap("User account id " +
                        userAccount.getUserId(),
                "New " + fieldName + ": " + logValue,
                logMessage);
    }

    public UserAccountInternalReadOnlyDTO executeUserAccountUpdate(final UserAccount userAccount,
                                                                   final String logMessage,
                                                                   final Consumer<UserAccount> updateField) {
        updateField.accept(userAccount);

        return saveAndGetDTO(userAccount, logMessage);
    }










}
