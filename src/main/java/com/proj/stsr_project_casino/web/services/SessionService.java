package com.proj.stsr_project_casino.web.services;

import com.proj.stsr_project_casino.data.entities.User;
import com.proj.stsr_project_casino.data.repositories.SessionRepository;
import com.proj.stsr_project_casino.web.records.SessionDTO;
import com.proj.stsr_project_casino.web.records.SessionKeyDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class SessionService {
    private final SessionRepository sessionRepository;

    @Autowired
    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public boolean validateSession(SessionKeyDTO key) {
        return sessionRepository.findById(key.sessionKey()).isPresent();
    }

    public SessionDTO getSession(User user) {
        var session = sessionRepository.findSessionByUser(user);

        if (session == null) {
            addSession(user);
            session = sessionRepository.findSessionByUser(user);
        }

        if (!session.getRemoveAfter().isAfter(LocalDateTime.now())) {
            sessionRepository.delete(session);
            return null;
        }

        return new SessionDTO(session);
    }

    public void addSession(User user) {
        sessionRepository.create(
            new SessionDTO(
                    getSessionKey(),
                    user
            ),
            LocalDateTime.now().plusMinutes(10)
        );
    }

    private String getSessionKey() {
        StringBuilder builder = new StringBuilder();
        var r = new Random();

        for (int i = 0; i < 32; i++) {
            builder.append((char) ('a' + r.nextInt(26)));
        }

        return builder.toString();
    }
}
