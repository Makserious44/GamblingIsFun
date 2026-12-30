package com.proj.stsr_project_casino.web.controllers;

import com.proj.stsr_project_casino.web.records.LoginDTO;
import com.proj.stsr_project_casino.web.records.UserDTO;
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
    public UserDTO login(@Valid @RequestBody LoginDTO info, BindingResult result) {
        System.out.println(result.hasErrors());
        return service.loginUser(info);
    }
}
