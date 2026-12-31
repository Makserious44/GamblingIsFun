package com.proj.stsr_project_casino.web.services;

import com.proj.stsr_project_casino.data.entities.User;
import com.proj.stsr_project_casino.data.repositories.UserRepository;
import com.proj.stsr_project_casino.web.exceptions.PlayException;
import com.proj.stsr_project_casino.web.exceptions.UserSessionException;
import com.proj.stsr_project_casino.web.game.PlayResult;
import com.proj.stsr_project_casino.web.records.ResultDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Random;

@Service
public class GameService {
    private final int ROLL_COST;
    private final int WIN_MULTIPLIER;

    private static final Random random = new Random();
    private final UserRepository userRepository;
    private final SessionService sessionService;

    public GameService(
            @Value("${game.rollCost:160}") int rollCost,
            @Value("${game.winMultiplier:511}") int winMultiplier,
            UserRepository userRepository,
            SessionService sessionService
    ) {
        this.ROLL_COST = rollCost;
        this.WIN_MULTIPLIER = winMultiplier;
        this.userRepository = userRepository;
        this.sessionService = sessionService;
    }

    public ResultDTO getResults(String sessionKey) {
        var user = getUser(sessionKey);
        subtractMoney(user);

        Integer[] result = new Integer[3];

        for (int i = 0; i < 3; i++) {
            result[i] = PlayResult.values()[random.nextInt(8)].getValue();
        }

        if (checkVictory(result))
            addVictoryMoney(user);

        return new ResultDTO(result, user.getBalance());
    }

    private User getUser(String sessionKey) {
        var key = sessionService.validateSessionKey(sessionKey);
        var user = userRepository.findUserBySessionKey(key);
        if (user == null)
            throw new UserSessionException("Invalid session key");

        return user;
    }

    private void subtractMoney(User user) {
        if (user.getBalance() < ROLL_COST)
            throw new PlayException("Insufficient funds");

        user.setBalance(user.getBalance() - ROLL_COST);
        userRepository.save(user);
    }

    private boolean checkVictory(Integer[] result) {
        return Objects.equals(result[0], result[1]) && Objects.equals(result[1], result[2]);
    }

    private void addVictoryMoney(User user) {
        user.setBalance(user.getBalance() + ROLL_COST * WIN_MULTIPLIER);
        userRepository.save(user);
    }
}
