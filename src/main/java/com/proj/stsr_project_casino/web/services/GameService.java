package com.proj.stsr_project_casino.web.services;

import com.proj.stsr_project_casino.web.game.PlayResult;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class GameService {
    private static final Random random = new Random();

    public static PlayResult[] getResults() {
        PlayResult[] result = new PlayResult[3];

        for (int i = 0; i < 3; i++) {
            result[i] = PlayResult.values()[random.nextInt(8)];
        }

        return result;
    }
}
