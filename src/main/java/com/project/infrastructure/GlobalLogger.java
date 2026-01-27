package com.project.infrastructure;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.infrastructure.service.TransactionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class GlobalLogger {
    private static final Logger logger = LoggerFactory.getLogger(GlobalLogger.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private final TransactionService transactionService;

    public GlobalLogger(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    public void globalLog(String msg, Object object, boolean isError) {
        if (object == null) {
            if (isError) {
                logger.error(msg);
            }else {
                logger.info(msg);
            }
        }else {
            try {
                String toJson = objectMapper.writeValueAsString(object);
                if (isError) {
                    logger.error("{} {}", msg, toJson);
                }else {
                    logger.info("{} {}", msg, toJson);
                }
            }catch (Exception e) {

            }
        }
    }


    public void globalLogSetPage(final Page<?> found) {
        globalLog("Successfully view page.",
                "Elements: " + found.getTotalElements() +
                        ". \nTotal Page: " + found.getTotalPages() +
                        ". \nSize: " + found.getSize(),
                false);
    }

    public void globalLogSetMap(final Map<?, ?> found) {
        globalLog("Successfully mapped.",
                "Elements: " + found.size(),
                false);
    }


    public Map<String, Object> logAndReturnUpdatedMap(final String keyString,
                                                      final Object value,
                                                      final String logMessage) {
        Map<String, Object> updatedMap = new HashMap<>();
        updatedMap.put(keyString, value);
        globalLog(logMessage
                , updatedMap
                , false);

        return updatedMap;
    }


    public void transactionLog(final String successMsg, final String failedMsg) {
        transactionService.transactionLog(
                () -> globalLog(successMsg, null, false),
                () -> globalLog(failedMsg, null, true)
        );
    }



}
