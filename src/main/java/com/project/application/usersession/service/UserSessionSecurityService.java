package com.project.application.usersession.service;


import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.stats.CacheStats;
import com.project.infrastructure.service.TransactionService;
import com.project.infrastructure.service.PasswordEncoderService;
import com.project.infrastructure.service.SecureRandomService;
import com.project.application.usersession.service.caching.CachedUserSessionClient;
import com.project.application.usersession.service.caching.CachedUserSessionServer;
import com.project.application.usersession.service.util.UserSessionFinderService;
import com.project.infrastructure.config.TokenConfig;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.model.UserSession;
import com.project.infrastructure.repository.UserSessionRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class UserSessionSecurityService {
    private final UserSessionRepository userSessionRepository;
    private final TokenConfig tokenConfig;
    private final PasswordEncoderService passwordEncoderService;
    private final SecureRandomService secureRandomService;
    private final Cache<Long, CachedUserSessionServer> userSessionCacheServer;
    private final Cache<Long, CachedUserSessionClient>  userSessionCacheClient;
    private final TransactionService transactionService;
    private final UserSessionFinderService userSessionFinderService;


    public UserSessionSecurityService(UserSessionRepository userSessionRepository,
                                      TokenConfig tokenConfig,
                                      PasswordEncoderService passwordEncoderService,
                                      SecureRandomService secureRandomService,
                                      @Qualifier(value = "userSessionCacheServer") Cache<Long, CachedUserSessionServer>
                                      userSessionCacheServer,
                                      @Qualifier(value = "userSessionCacheClient") Cache<Long, CachedUserSessionClient>
                              userSessionCacheClient,
                                      TransactionService transactionService,
                                      UserSessionFinderService userSessionFinderService) {
        this.userSessionRepository = userSessionRepository;
        this.tokenConfig = tokenConfig;
        this.passwordEncoderService = passwordEncoderService;
        this.secureRandomService = secureRandomService;
        this.userSessionCacheServer = userSessionCacheServer;
        this.userSessionCacheClient = userSessionCacheClient;
        this.transactionService = transactionService;
        this.userSessionFinderService = userSessionFinderService;

    }




    private boolean isServerSessionExists(final Long keyId) {
        return userSessionCacheServer.getIfPresent(keyId) != null;
    }

    private boolean isClientSessionExists(final Long keyId) {
        return userSessionCacheClient.getIfPresent(keyId) != null;
    }



    public CachedUserSessionServer getCachedUserSessionServer(final Long idKey) {
        return userSessionCacheServer.getIfPresent(idKey);
    }

    public CachedUserSessionClient getCachedUserSessionClient(final Long idKey) {
        return userSessionCacheClient.getIfPresent(idKey);
    }

    public boolean isExistsAndValid(final Long keyId, final String tokenIdentifier) {
        CachedUserSessionServer server = getCachedUserSessionServer(keyId);


        return server != null && passwordEncoderService.isHashedMatched(tokenIdentifier,
                server.getSessionToken());
    }

    private void revokeCache(final Long sessionId) {
        userSessionCacheServer.invalidate(sessionId);
        userSessionCacheClient.invalidate(sessionId);
    }

    private void putCacheServerClient(final Long sessionId,
                                      final CachedUserSessionServer cachedUserSessionServer,
                                      final CachedUserSessionClient cachedUserSessionClient) {
        //I have no idea if caffeine automatically reset expireAfterWrite for each .put on the same key
        //could invalidate then .put the same key (?)

        Runnable serverCache = () -> userSessionCacheServer.put(sessionId, cachedUserSessionServer);
        Runnable clientCache = () -> userSessionCacheClient.put(sessionId, cachedUserSessionClient);

        transactionService.runAfterCommit(serverCache, clientCache);
    }


    public void revokeAllSessions(final Long sessionId) {
        userSessionRepository.deleteById(sessionId);
        revokeCache(sessionId);

    }


    public CachedUserSessionClient extendSession(final Long sessionId) {
        UserSession userSession = userSessionFinderService.quickGetUserSession(sessionId);
        CachedUserSessionServer cachedUserSessionServer = getCachedUserSessionServer(sessionId);
        CachedUserSessionClient cachedUserSessionClient = getCachedUserSessionClient(sessionId);

        if (userSession == null || cachedUserSessionServer == null ||
                cachedUserSessionClient == null) {
            throw new Forbidden("Invalid session.");
        }


        userSession.changeExpireAt(userSession.getExpireAt()
                .plus(tokenConfig.getSessionTokenLifeTime(), ChronoUnit.MINUTES));


        putCacheServerClient(sessionId,
                cachedUserSessionServer,
                cachedUserSessionClient);

        CacheStats cacheStats = userSessionCacheClient.stats();




        userSessionRepository.save(userSession);

        return cachedUserSessionClient;
    }



    public void deleteAllSessionByUserAccount(final UserAccount userAccount) {
        List<Long> sessionIds = userSessionRepository.getAllSessionIdFromUserId(userAccount.getUserId());

        userSessionRepository.clearSession(userAccount);

        Runnable runnable = () -> sessionIds.forEach(s -> revokeCache(s));
        transactionService.runAfterCommit(runnable);

    }

    public CachedUserSessionClient createUserSession(final UserAccount userAccount,
                                                     final String ipAddress) {

        String secureToken = secureRandomService.generateSecureToken(40);

        LocalDateTime expireAt =  LocalDateTime.now()
                .plus(tokenConfig.getSessionTokenLifeTime(), ChronoUnit.MINUTES);


        String hashedToken = passwordEncoderService.hashed(secureToken);
        String hashedIpAddress = passwordEncoderService.hashed(ipAddress);

        UserSession userSession = new UserSession(userAccount,
                hashedToken,
                hashedIpAddress,
                expireAt);

        UserSession saved = userSessionRepository.save(userSession);

        Long userAccountId = userAccount.getUserId();
        Long sessionId = saved.getSessionId();

        CachedUserSessionServer cachedUserSessionServer = CachedUserSessionServer.builder()
                .userAccountId(userAccountId)
                .sessionId(sessionId)
                .sessionToken(hashedToken)
                .ipAddress(hashedIpAddress)
                .expireAt(expireAt)
                .build();

        CachedUserSessionClient cachedUserSessionClient = CachedUserSessionClient.builder()
                .sessionId(sessionId)
                .sessionToken(secureToken)
                .build();

        if (!isServerSessionExists(sessionId) && !isClientSessionExists(sessionId)) {
            putCacheServerClient(sessionId,
                    cachedUserSessionServer,
                    cachedUserSessionClient);

        }






        return cachedUserSessionClient;

    }




}
