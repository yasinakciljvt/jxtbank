package com.jxtbank.controller;

import com.jxtbank.dto.request.TransferRequest;
import com.jxtbank.dto.response.TransactionResponse;
import com.jxtbank.entity.Transaction;
import com.jxtbank.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/transfer")
    public Transaction transfer(@RequestBody @Valid TransferRequest request) {
        return transactionService.transfer(request);
    }

    @GetMapping("/{accountId}")
    public List<TransactionResponse> getTransactions(@PathVariable Long accountId) {
        return transactionService.getTransactionsByAccount(accountId);
    }
}