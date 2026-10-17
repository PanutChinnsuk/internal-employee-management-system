package com.project.infrastructure.service;

import com.project.core.AppUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;


@Service
public class TransactionService {
    private final AppUtils appUtils;

    public TransactionService(AppUtils appUtils) {
        this.appUtils = appUtils;
    }

    public void transactionLog(Runnable success, Runnable failure) {
        if (TransactionSynchronizationManager.isActualTransactionActive()) {
            TransactionSynchronizationManager.registerSynchronization(
                    new TransactionSynchronization() {
                        @Override
                        public void afterCompletion(int status) {
                            if (status == STATUS_COMMITTED) {
                                success.run();
                            }else if (status == STATUS_ROLLED_BACK) {
                                failure.run();
                            }
                        }
                    }

            );
        }else {
            success.run();
        }



    }

    public void runAfterCommit(Runnable... runnable) {
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                        for (Runnable r : runnable) {
                            r.run();

                        }
                    }
                }
        );
    }



}
