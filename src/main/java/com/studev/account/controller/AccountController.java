package com.studev.account.controller;

import com.studev.account.request.AccountRequest;
import com.studev.account.response.AccountResponse;
import com.studev.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/account")
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/signup")
    public ResponseEntity<AccountResponse> signUp(@RequestBody AccountRequest request) {
        return ResponseEntity.ok(accountService.signUp(request));
    }
}
