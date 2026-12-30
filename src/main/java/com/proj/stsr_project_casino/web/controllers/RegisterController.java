package com.proj.stsr_project_casino.web.controllers;

import com.proj.stsr_project_casino.web.records.RegisterInfo;
import com.proj.stsr_project_casino.web.records.UserInfo;
import com.proj.stsr_project_casino.web.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
public class RegisterController {
    private final UserService service;

    @Autowired
    public RegisterController(UserService service) { this.service = service; }

    @RequestMapping(value = "/register", produces = "application/json", method = RequestMethod.POST)
    @ResponseBody
    public UserInfo register(@Valid @RequestBody RegisterInfo info, BindingResult result) {
        System.out.println(result.getAllErrors());
        return service.registerUser(info);
    }
}
