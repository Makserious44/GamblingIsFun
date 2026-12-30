package com.proj.stsr_project_casino.web.controllers;

import com.proj.stsr_project_casino.web.records.BalanceInfo;
import com.proj.stsr_project_casino.web.records.UserInfo;
import com.proj.stsr_project_casino.web.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
public class BalanceController {
    private final UserService service;

    @Autowired
    public BalanceController(UserService service) { this.service = service; }

    @RequestMapping(value = "/deposit", produces = "application/json", method = RequestMethod.POST)
    public UserInfo deposit(@Valid @RequestBody BalanceInfo info, BindingResult result) {
        System.out.println(result.hasErrors());
        return service.deposit(info);
    }

    @RequestMapping(value = "/withdraw", produces = "application/json", method = RequestMethod.POST)
    public UserInfo withdraw(@Valid @RequestBody BalanceInfo info, BindingResult result) {
        System.out.println(result.hasErrors());
        return service.withdraw(info);
    }
}
