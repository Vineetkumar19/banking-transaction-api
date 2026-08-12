package com.banking.banking_transaction_api.controller;

import com.banking.banking_transaction_api.dto.AccountResponse;
import com.banking.banking_transaction_api.dto.TransactionResponse;
import com.banking.banking_transaction_api.dto.TransferRequest;
import com.banking.banking_transaction_api.service.TransactionService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    // GET TRANSACTIONS
    @GetMapping("/{id}/transactions")
    public Page<TransactionResponse> getTransactions(
            @PathVariable Long id,
            @RequestParam(required = false) String type,
            Pageable pageable) {

        return transactionService.getTransactions(
                id,
                type,
                pageable
        );
    }


    // TRANSFER MONEY
    @PostMapping("/{id}/transfer")
    public AccountResponse transfer(
            @PathVariable Long id,
            @Valid @RequestBody TransferRequest request) {

        return transactionService.transfer(
                id,
                request.getToAccountId(),
                request.getAmount()
        );
    }
}