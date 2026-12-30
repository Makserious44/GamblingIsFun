package com.proj.stsr_project_casino.web.records;

import jakarta.validation.constraints.NotNull;

public record LoginDTO(
        @NotNull String login,
        @NotNull String password
) {}
