package com.jxtbank.mapper;

import com.jxtbank.dto.response.AccountResponse;
import com.jxtbank.entity.Account;

public class AccountMapper {

    public static AccountResponse toResponse(Account account) {
        return AccountResponse.builder()
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .currency(account.getCurrency())
                .build();
    }
}