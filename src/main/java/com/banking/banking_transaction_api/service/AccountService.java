package com.banking.banking_transaction_api.service;

import com.banking.banking_transaction_api.dto.AccountRequest;
import com.banking.banking_transaction_api.dto.AccountResponse;
import com.banking.banking_transaction_api.entity.Account;
import com.banking.banking_transaction_api.entity.Customer;
import com.banking.banking_transaction_api.exception.AccountNotFoundException;
import com.banking.banking_transaction_api.exception.InsufficientBalanceException;
import com.banking.banking_transaction_api.exception.InvalidAmountException;
import com.banking.banking_transaction_api.repository.AccountRepository;
import com.banking.banking_transaction_api.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final TransactionService transactionService;

    public AccountService(
            AccountRepository accountRepository,
            CustomerRepository customerRepository,
            TransactionService transactionService) {

        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.transactionService = transactionService;
    }


    // CREATE ACCOUNT
    public AccountResponse createAccount(AccountRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        Account account = new Account(
                request.getAccountNumber(),
                request.getBalance(),
                customer
        );

        Account savedAccount = accountRepository.save(account);

        return new AccountResponse(
                savedAccount.getId(),
                savedAccount.getAccountNumber(),
                savedAccount.getBalance(),
                savedAccount.getCustomer().getId()
        );
    }


    // GET ACCOUNT BY ID
    public AccountResponse getAccountById(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getCustomer().getId()
        );
    }


    // DEPOSIT
    @Transactional
    public AccountResponse deposit(Long id, BigDecimal amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero"
            );
        }

        // Add money
        account.setBalance(
                account.getBalance().add(amount)
        );

        accountRepository.save(account);

        // Save transaction
        transactionService.createTransaction(
                amount,
                "DEPOSIT",
                account
        );

        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getCustomer().getId()
        );
    }


    // WITHDRAW
    @Transactional
    public AccountResponse withdraw(Long id, BigDecimal amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero"
            );
        }

        if (account.getBalance().compareTo(amount) < 0) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance"
            );
        }

        // Subtract money
        account.setBalance(
                account.getBalance().subtract(amount)
        );

        accountRepository.save(account);

        // Save transaction
        transactionService.createTransaction(
                amount,
                "WITHDRAW",
                account
        );

        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getCustomer().getId()
        );
    }
}