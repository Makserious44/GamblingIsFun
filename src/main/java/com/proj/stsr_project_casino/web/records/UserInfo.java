package com.proj.stsr_project_casino.web.records;

import com.proj.stsr_project_casino.data.entities.User;

public record UserInfo(
        String sessionKey,
        int id,
        String email,
        int balance
) {
    public UserInfo(User user, String sessionKey) {
        this(
                sessionKey,
                user.getId(),
                user.getEmail(),
                user.getBalance()
        );
    }
}
