package com.proj.stsr_project_casino.web.records;

import jakarta.validation.constraints.NotNull;

public record RegisterInfo(
   @NotNull String login,
   @NotNull String email,
   @NotNull String password
) {}
