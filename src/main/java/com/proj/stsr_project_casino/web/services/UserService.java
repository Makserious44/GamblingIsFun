package com.proj.stsr_project_casino.web.services;

import com.proj.stsr_project_casino.data.entities.User;
import com.proj.stsr_project_casino.data.repositories.UserRepository;
import com.proj.stsr_project_casino.web.exceptions.UserRegisterException;
import com.proj.stsr_project_casino.web.exceptions.UserSessionException;
import com.proj.stsr_project_casino.web.records.BalanceDTO;
import com.proj.stsr_project_casino.web.records.LoginDTO;
import com.proj.stsr_project_casino.web.records.RegisterDTO;
import com.proj.stsr_project_casino.web.records.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final SessionService sessionService;

    public UserDTO loginUser(LoginDTO info) {
        var user = userRepository.findUserByLoginAndPassword(info.login(), info.password());
        var session = sessionService.getSession(user);
        return new UserDTO(user, session.sessionKey());
    }

    public UserDTO registerUser(RegisterDTO info) throws UserRegisterException {
        try {
            var user = userRepository.save(new User(null, info.login(), info.email(), info.password(), 0));
            var session = sessionService.getSession(user);
            return new UserDTO(user, session.sessionKey());
        }
        catch (Exception e) {
            System.out.println("Exception occurred");
            throw new UserRegisterException("Can't register user: already exists", e);
        }
    }

    public UserDTO deposit(BalanceDTO info) {
        if (info.amount() <= 0)
            throw new IllegalArgumentException("Deposit amount can't be non-positive");

        var sessionKey = sessionService.validateSessionKey(info.sessionKey());
        var user = userRepository.findUserBySessionKey(sessionKey);
        if (user == null)
            throw new UserSessionException("Session key is invalid");

        user.setBalance(user.getBalance() + info.amount());
        userRepository.save(user);

        return new UserDTO(user, info.sessionKey());
    }

    public UserDTO withdraw(BalanceDTO info) {
        if (info.amount() <= 0)
            throw new IllegalArgumentException("Withdraw amount can't be non-positive");

        var sessionKey = sessionService.validateSessionKey(info.sessionKey());
        var user = userRepository.findUserBySessionKey(sessionKey);
        if (user == null)
            throw new UserSessionException("Session key is invalid");

        if (info.amount() > user.getBalance())
            throw new IllegalArgumentException("Insufficient balance");

        user.setBalance(user.getBalance() - info.amount());
        userRepository.save(user);

        return new UserDTO(user, info.sessionKey());
    }
}
