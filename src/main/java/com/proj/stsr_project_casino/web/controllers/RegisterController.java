package com.proj.stsr_project_casino.web.controllers;

import com.proj.stsr_project_casino.web.records.RegisterDTO;
import com.proj.stsr_project_casino.web.records.UserDTO;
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
    public UserDTO register(@Valid @RequestBody RegisterDTO info, BindingResult result) {
        System.out.println(result.getAllErrors());
        return service.registerUser(info);
    }
}
