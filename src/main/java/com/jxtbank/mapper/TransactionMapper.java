package com.jxtbank.mapper;

import com.jxtbank.dto.response.TransactionResponse;
import com.jxtbank.entity.Transaction;

public class TransactionMapper {

    public static TransactionResponse toResponse(Transaction tx) {
        return TransactionResponse.builder()
                .fromAccount(tx.getFromAccount().getAccountNumber())
                .toAccount(tx.getToAccount().getAccountNumber())
                .amount(tx.getAmount())
                .type(tx.getTransactionType())
                .status(tx.getStatus())
                .createdAt(tx.getCreatedAt())
                .build();
    }
}