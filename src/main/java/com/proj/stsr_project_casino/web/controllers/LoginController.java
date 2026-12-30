package com.proj.stsr_project_casino.web.controllers;

import com.proj.stsr_project_casino.web.records.LoginInfo;
import com.proj.stsr_project_casino.web.records.UserInfo;
import com.proj.stsr_project_casino.web.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
public class LoginController {
    private final UserService service;

    @Autowired
    public LoginController(UserService service) {
        this.service = service;
    }

    @RequestMapping(value = "/login", produces = "application/json", method = RequestMethod.POST)
    @ResponseBody
    public UserInfo login(@Valid @RequestBody LoginInfo info, BindingResult result) {
        System.out.println(result.hasErrors());
        return service.loginUser(info);
    }
}
