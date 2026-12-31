package com.proj.stsr_project_casino.web.services;

import com.proj.stsr_project_casino.data.repositories.UserRepository;
import com.proj.stsr_project_casino.web.exceptions.UserSessionException;
import com.proj.stsr_project_casino.web.records.AccountDTO;
import com.proj.stsr_project_casino.web.records.ErrorDTO;
import com.proj.stsr_project_casino.web.records.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final UserRepository userRepository;
    private final SessionService sessionService;

    public ErrorDTO updateInfo(AccountDTO info, int id) {
        var sessionKey = sessionService.validateSessionKey(info.sessionKey());
        var user = userRepository.findUserBySessionKey(sessionKey);
        if (user == null || user.getId() != id)
            throw new UserSessionException("Incorrect session key");

        if (info.login() != null) { user.setLogin(info.login()); }
        if (info.email() != null) { user.setEmail(info.email()); }

        userRepository.save(user);

        return new ErrorDTO(200, "Updated successfully");
    }

    public ErrorDTO deleteAccount(AccountDTO info, int id) {
        var sessionKey = sessionService.validateSessionKey(info.sessionKey());
        var user = userRepository.findUserBySessionKey(sessionKey);
        if (user == null || user.getId() != id)
            throw new UserSessionException("Incorrect session key");

        if (!user.getLogin().equals(info.login()) || !user.getPassword().equals(info.password()))
            throw new UserSessionException("Incorrect account info");

        userRepository.delete(user);

        return new ErrorDTO(200, "Deleted successfully");
    }
}
