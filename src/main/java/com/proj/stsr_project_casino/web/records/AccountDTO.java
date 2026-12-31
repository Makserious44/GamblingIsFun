package com.proj.stsr_project_casino.web.records;

import jakarta.validation.constraints.NotNull;

public record AccountDTO(
        @NotNull String sessionKey,
        String login,
        String email,
        String oldPassword,
        String newPassword
) {}
