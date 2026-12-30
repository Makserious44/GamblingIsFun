package com.proj.stsr_project_casino.web.controllers;

import com.proj.stsr_project_casino.web.records.BalanceDTO;
import com.proj.stsr_project_casino.web.records.UserDTO;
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
    public UserDTO deposit(@Valid @RequestBody BalanceDTO info, BindingResult result) {
        System.out.println(result.hasErrors());
        return service.deposit(info);
    }

    @RequestMapping(value = "/withdraw", produces = "application/json", method = RequestMethod.POST)
    public UserDTO withdraw(@Valid @RequestBody BalanceDTO info, BindingResult result) {
        System.out.println(result.hasErrors());
        return service.withdraw(info);
    }
}
