package com.proj.stsr_project_casino.web.records;

import jakarta.validation.constraints.NotNull;

public record BalanceInfo (
    @NotNull String sessionKey,
    @NotNull int amount
) {}
