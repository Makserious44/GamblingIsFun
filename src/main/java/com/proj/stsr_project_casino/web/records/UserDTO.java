package com.proj.stsr_project_casino.web.records;

import com.proj.stsr_project_casino.data.entities.User;

public record UserDTO(
        String sessionKey,
        int id,
        String email,
        int balance
) {
    public UserDTO(User user, String sessionKey) {
        this(
                sessionKey,
                user.getId(),
                user.getEmail(),
                user.getBalance()
        );
    }
}
