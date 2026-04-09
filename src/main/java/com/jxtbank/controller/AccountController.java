package com.jxtbank.controller;

import com.jxtbank.dto.request.CreateAccountRequest;
import com.jxtbank.dto.request.DepositRequest;
import com.jxtbank.dto.request.WithdrawRequest;
import com.jxtbank.dto.response.AccountResponse;
import com.jxtbank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    // CREATE ACCOUNT
    @PostMapping
    public AccountResponse createAccount(@RequestBody @Valid CreateAccountRequest request) {
        return accountService.createAccount(request);
    }

    // GET ACCOUNTS BY USER
    @GetMapping("/user/{userId}")
    public List<AccountResponse> getAccountsByUser(@PathVariable Long userId) {
        return accountService.getAccountsByUser(userId);
    }

    // GET SINGLE ACCOUNT
    @GetMapping("/{accountNumber}")
    public AccountResponse getAccountByNumber(@PathVariable String accountNumber) {
        return accountService.getAccountByNumber(accountNumber);
    }

    // DEPOSIT
    @PostMapping("/deposit")
    public AccountResponse deposit(@RequestBody @Valid DepositRequest request) {
        return accountService.deposit(request);
    }

    // WITHDRAW
    @PostMapping("/withdraw")
    public AccountResponse withdraw(@RequestBody @Valid WithdrawRequest request) {
        return accountService.withdraw(request);
    }
}