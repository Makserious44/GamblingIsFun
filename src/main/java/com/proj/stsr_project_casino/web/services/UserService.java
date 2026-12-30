package com.proj.stsr_project_casino.web.services;

import com.proj.stsr_project_casino.data.entities.User;
import com.proj.stsr_project_casino.data.repositories.SessionRepository;
import com.proj.stsr_project_casino.data.repositories.UserRepository;
import com.proj.stsr_project_casino.web.exceptions.UserRegisterException;
import com.proj.stsr_project_casino.web.exceptions.UserSessionException;
import com.proj.stsr_project_casino.web.records.BalanceInfo;
import com.proj.stsr_project_casino.web.records.LoginInfo;
import com.proj.stsr_project_casino.web.records.RegisterInfo;
import com.proj.stsr_project_casino.web.records.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final SessionService sessionService;

    @Autowired
    public UserService(UserRepository userRepository, SessionService sessionService) {
        this.userRepository = userRepository;
        this.sessionService = sessionService;
    }

    public UserInfo loginUser(LoginInfo info) {
        var user = userRepository.findUserByLoginAndPassword(info.login(), info.password());
        var session = sessionService.getSession(user);
        return new UserInfo(user, session.sessionKey());
    }

    public UserInfo registerUser(RegisterInfo info) throws UserRegisterException {
        try {
            var user = userRepository.save(new User(null, info.login(), info.email(), info.password(), 0));
            var session = sessionService.getSession(user);
            return new UserInfo(user, session.sessionKey());
        }
        catch (Exception e) {
            System.out.println("Exception occurred");
            throw new UserRegisterException("Can't register user: already exists", e);
        }
    }

    public UserInfo deposit(BalanceInfo info) {
        if (info.amount() <= 0)
            throw new IllegalArgumentException("Deposit amount can't be non-positive");

        var user = userRepository.findUserBySessionKey(info.sessionKey());
        if (user == null)
            throw new UserSessionException("Session key is invalid");

        user.setBalance(user.getBalance() + info.amount());
        userRepository.save(user);

        return new UserInfo(user, info.sessionKey());
    }

    public UserInfo withdraw(BalanceInfo info) {
        if (info.amount() <= 0)
            throw new IllegalArgumentException("Withdraw amount can't be non-positive");

        var user = userRepository.findUserBySessionKey(info.sessionKey());
        if (user == null)
            throw new UserSessionException("Session key is invalid");

        if (info.amount() > user.getBalance())
            throw new IllegalArgumentException("Insufficient balance");

        user.setBalance(user.getBalance() - info.amount());
        userRepository.save(user);

        return new UserInfo(user, info.sessionKey());
    }
}
