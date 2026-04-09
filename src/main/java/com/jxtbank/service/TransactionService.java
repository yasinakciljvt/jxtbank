package com.jxtbank.service;

import com.jxtbank.dto.request.TransferRequest;
import com.jxtbank.dto.response.TransactionResponse;
import com.jxtbank.entity.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction transfer(TransferRequest request);

    List<TransactionResponse> getTransactionsByAccount(Long accountId);
}