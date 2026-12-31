package com.proj.stsr_project_casino.web.controllers;

import com.proj.stsr_project_casino.web.records.AccountDTO;
import com.proj.stsr_project_casino.web.records.ErrorDTO;
import com.proj.stsr_project_casino.web.records.UserDTO;
import com.proj.stsr_project_casino.web.services.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@CrossOrigin
public class AccountController {
    private final AccountService accountService;

    @PatchMapping(value = "/{id}", produces = "application/json")
    public ErrorDTO updateAccountInfo(@Valid @RequestBody AccountDTO info, @PathVariable int id, BindingResult result) {
        System.out.println(result.hasErrors());
        return accountService.updateInfo(info, id);
    }

    @PostMapping(value = "/{id}/delete", produces = "application/json")
    public ErrorDTO deleteAccount(@Valid @RequestBody AccountDTO info, @PathVariable int id, BindingResult result) {
        System.out.println(result.hasErrors());
        return accountService.deleteAccount(info, id);
    }

    @PostMapping(value = "/{id}/update-password", produces = "application/json")
    public ErrorDTO updatePassword(@Valid @RequestBody AccountDTO info, @PathVariable int id, BindingResult result) {
        System.out.println(result.hasErrors());
        return accountService.updatePassword(info, id);
    }
}
