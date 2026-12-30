package com.proj.stsr_project_casino.web.records;

import com.proj.stsr_project_casino.data.entities.Session;
import com.proj.stsr_project_casino.data.entities.User;
import jakarta.validation.constraints.NotNull;

public record SessionInfo(
   @NotNull String sessionKey,
   @NotNull User user
) {
    public SessionInfo(Session session) {
        this(session.getSessionKey(), session.getUser());
    }
}
