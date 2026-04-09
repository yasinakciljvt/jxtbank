package com.jxtbank.service.impl;

import com.jxtbank.dto.request.TransferRequest;
import com.jxtbank.dto.response.TransactionResponse;
import com.jxtbank.entity.*;
import com.jxtbank.exception.AccountNotFoundException;
import com.jxtbank.exception.InsufficientBalanceException;
import com.jxtbank.exception.InvalidTransactionException;
import com.jxtbank.mapper.TransactionMapper;
import com.jxtbank.repository.AccountRepository;
import com.jxtbank.repository.TransactionRepository;
import com.jxtbank.service.TransactionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Override
    @Transactional
    public Transaction transfer(TransferRequest request) {

        Account from = accountRepository.findByAccountNumber(request.getFromAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException("From account not found"));

        Account to = accountRepository.findByAccountNumber(request.getToAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException("To account not found"));

        if (from.getId().equals(to.getId())) {
            throw new InvalidTransactionException("Same account transfer not allowed");
        }

        if (request.getAmount().signum() <= 0) {
            throw new InvalidTransactionException("Invalid amount");
        }

        if (from.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        from.setBalance(from.getBalance().subtract(request.getAmount()));
        to.setBalance(to.getBalance().add(request.getAmount()));

        Transaction tx = Transaction.builder()
                .fromAccount(from)
                .toAccount(to)
                .amount(request.getAmount())
                .transactionType(TransactionType.TRANSFER)
                .status(TransactionStatus.SUCCESS)
                .build();

        accountRepository.save(from);
        accountRepository.save(to);

        return transactionRepository.save(tx);
    }

    @Override
    public List<TransactionResponse> getTransactionsByAccount(Long accountId) {

        List<Transaction> transactions =
                transactionRepository.findByFromAccount_Id(accountId);

        return transactions.stream()
                .map(TransactionMapper::toResponse)
                .toList();
    }
}