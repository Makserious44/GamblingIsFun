package com.proj.stsr_project_casino.web.services;

import com.proj.stsr_project_casino.data.entities.Session;
import com.proj.stsr_project_casino.data.entities.User;
import com.proj.stsr_project_casino.data.repositories.SessionRepository;
import com.proj.stsr_project_casino.web.records.SessionDTO;
import com.proj.stsr_project_casino.web.records.SessionKeyDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class SessionService {
    private final int SESSION_LIFETIME_MINUTES;
    private final SessionRepository sessionRepository;

    @Autowired
    public SessionService(
            @Value("${session.expirationTime}") int sessionLifetimeMinutes,
            SessionRepository sessionRepository
    ) {
        this.SESSION_LIFETIME_MINUTES = sessionLifetimeMinutes;
        this.sessionRepository = sessionRepository;
    }

    public boolean validateSession(SessionKeyDTO key) {
        return sessionRepository.findById(key.sessionKey()).isPresent();
    }

    private boolean checkExpiration(Session session) {
        return !session.getRemoveAfter().isAfter(LocalDateTime.now());
    }

    private Session getSessionKey(User user) {
        var session = sessionRepository.findSessionByUser(user);

        if (checkExpiration(session)) {
            sessionRepository.delete(session);
            return null;
        }

        return session;
    }

    private String getSessionKey() {
        StringBuilder builder = new StringBuilder();
        var r = new Random();

        for (int i = 0; i < 32; i++) {
            builder.append((char) ('a' + r.nextInt(26)));
        }

        return builder.toString();
    }

    private void addSession(User user) {
        sessionRepository.create(
                new SessionDTO(
                        getSessionKey(),
                        user
                ),
                LocalDateTime.now().plusMinutes(SESSION_LIFETIME_MINUTES)
        );
    }

    public SessionDTO getSession(User user) {
        var session = getSessionKey(user);

        if (session == null) {
            addSession(user);
            return new SessionDTO(getSessionKey(user));
        }

        return new SessionDTO(session);
    }

    public String validateSessionKey(String sessionKey) {
        var session = sessionRepository.findById(sessionKey).orElse(null);

        if (session == null || checkExpiration(session)) {
            return null;
        }

        session.setRemoveAfter(LocalDateTime.now().plusMinutes(SESSION_LIFETIME_MINUTES));
        sessionRepository.save(session);

        return session.getSessionKey();
    }
}
