package com.banking.banking_transaction_api.controller;

import com.banking.banking_transaction_api.dto.AccountRequest;
import com.banking.banking_transaction_api.dto.AccountResponse;
import com.banking.banking_transaction_api.dto.DepositRequest;
import com.banking.banking_transaction_api.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }


    // CREATE ACCOUNT
    @PostMapping
    public AccountResponse createAccount(
            @RequestBody AccountRequest request) {

        return accountService.createAccount(request);
    }


    // GET ACCOUNT BY ID
    @GetMapping("/{id}")
    public AccountResponse getAccountById(
            @PathVariable Long id) {

        return accountService.getAccountById(id);
    }


    // DEPOSIT
    @PostMapping("/{id}/deposit")
    public AccountResponse deposit(
            @PathVariable Long id,
            @RequestBody DepositRequest request) {

        return accountService.deposit(
                id,
                request.getAmount()
        );
    }


    // WITHDRAW
    @PostMapping("/{id}/withdraw")
    public AccountResponse withdraw(
            @PathVariable Long id,
            @RequestBody DepositRequest request) {

        return accountService.withdraw(
                id,
                request.getAmount()
        );
    }
}