package com.proj.stsr_project_casino.web.controllers;

import com.proj.stsr_project_casino.web.records.ResultDTO;
import com.proj.stsr_project_casino.web.records.SessionKeyDTO;
import com.proj.stsr_project_casino.web.services.GameService;
import com.proj.stsr_project_casino.web.services.SessionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
public class PlayController {
    private final GameService gameService;

    public PlayController(GameService gameService) {
        this.gameService = gameService;
    }

    @RequestMapping(value = "/play", produces = "application/json", method = RequestMethod.POST)
    @ResponseBody
    public ResultDTO results(@Valid @RequestBody SessionKeyDTO info) {
        return gameService.getResults(info.sessionKey());
    }
}
