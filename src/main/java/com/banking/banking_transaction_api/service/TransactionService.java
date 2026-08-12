package com.banking.banking_transaction_api.service;

import com.banking.banking_transaction_api.dto.AccountResponse;
import com.banking.banking_transaction_api.dto.TransactionResponse;
import com.banking.banking_transaction_api.entity.Account;
import com.banking.banking_transaction_api.entity.Transaction;
import com.banking.banking_transaction_api.exception.AccountNotFoundException;
import com.banking.banking_transaction_api.exception.InsufficientBalanceException;
import com.banking.banking_transaction_api.exception.InvalidAmountException;
import com.banking.banking_transaction_api.repository.AccountRepository;
import com.banking.banking_transaction_api.repository.TransactionRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository) {

        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }


    // CREATE TRANSACTION
    public Transaction createTransaction(
            BigDecimal amount,
            String type,
            Account account) {

        Transaction transaction = new Transaction(
                amount,
                type,
                LocalDateTime.now(),
                account
        );

        return transactionRepository.save(transaction);
    }


    // GET TRANSACTIONS
    public Page<TransactionResponse> getTransactions(
            Long accountId,
            String type,
            Pageable pageable) {

        // Check account exists
        accountRepository.findById(accountId)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found"
                        ));

        Page<Transaction> transactions;

        // Filter by type
        if (type != null && !type.isBlank()) {

            transactions =
                    transactionRepository.findByAccountIdAndType(
                            accountId,
                            type.toUpperCase(),
                            pageable
                    );

        } else {

            // Get all transactions
            transactions =
                    transactionRepository.findByAccountId(
                            accountId,
                            pageable
                    );
        }

        // Entity → DTO
        return transactions.map(transaction ->
                new TransactionResponse(
                        transaction.getId(),
                        transaction.getAmount(),
                        transaction.getType(),
                        transaction.getTimestamp()
                )
        );
    }


    // TRANSFER MONEY
    @Transactional
    public AccountResponse transfer(
            Long fromAccountId,
            Long toAccountId,
            BigDecimal amount) {

        // Find sender
        Account fromAccount = accountRepository.findById(fromAccountId)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Sender account not found"
                        ));

        // Find receiver
        Account toAccount = accountRepository.findById(toAccountId)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Receiver account not found"
                        ));

        // Validate amount
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Transfer amount must be greater than zero"
            );
        }

        // Same account check
        if (fromAccountId.equals(toAccountId)) {

            throw new InvalidAmountException(
                    "Cannot transfer to the same account"
            );
        }

        // Check balance
        if (fromAccount.getBalance().compareTo(amount) < 0) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance"
            );
        }

        // Remove money from sender
        fromAccount.setBalance(
                fromAccount.getBalance().subtract(amount)
        );

        // Add money to receiver
        toAccount.setBalance(
                toAccount.getBalance().add(amount)
        );

        // Save both accounts
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);


        // Sender transaction
        createTransaction(
                amount,
                "TRANSFER_OUT",
                fromAccount
        );

        // Receiver transaction
        createTransaction(
                amount,
                "TRANSFER_IN",
                toAccount
        );


        // Return updated sender account
        return new AccountResponse(
                fromAccount.getId(),
                fromAccount.getAccountNumber(),
                fromAccount.getBalance(),
                fromAccount.getCustomer().getId()
        );
    }
}