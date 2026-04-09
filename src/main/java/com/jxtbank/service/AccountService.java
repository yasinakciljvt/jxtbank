package com.jxtbank.service;

import com.jxtbank.dto.request.CreateAccountRequest;
import com.jxtbank.dto.request.DepositRequest;
import com.jxtbank.dto.request.WithdrawRequest;
import com.jxtbank.dto.response.AccountResponse;
import com.jxtbank.entity.Account;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest request);

    List<AccountResponse> getAccountsByUser(Long userId);

    AccountResponse deposit(DepositRequest request);

    AccountResponse withdraw(WithdrawRequest request);

    AccountResponse getAccountByNumber(String accountNumber);
}