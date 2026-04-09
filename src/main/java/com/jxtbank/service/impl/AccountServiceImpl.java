package com.jxtbank.service.impl;

import com.jxtbank.dto.request.CreateAccountRequest;
import com.jxtbank.dto.request.DepositRequest;
import com.jxtbank.dto.request.WithdrawRequest;
import com.jxtbank.dto.response.AccountResponse;
import com.jxtbank.entity.Account;
import com.jxtbank.entity.User;
import com.jxtbank.exception.AccountNotFoundException;
import com.jxtbank.exception.InsufficientBalanceException;
import com.jxtbank.exception.UserNotFoundException;
import com.jxtbank.mapper.AccountMapper;
import com.jxtbank.repository.AccountRepository;
import com.jxtbank.repository.UserRepository;
import com.jxtbank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    @Override
    public AccountResponse createAccount(CreateAccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Account account = Account.builder()
                .accountNumber(UUID.randomUUID().toString())
                .currency(request.getCurrency())
                .balance(BigDecimal.ZERO)
                .user(user)
                .build();

        return AccountMapper.toResponse(accountRepository.save(account));
    }

    @Override
    public List<AccountResponse> getAccountsByUser(Long userId) {

        List<Account> accounts = accountRepository.findByUser_Id(userId);

        return accounts.stream()
                .map(AccountMapper::toResponse)
                .toList();
    }

    @Override
    public AccountResponse deposit(DepositRequest request) {

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        account.setBalance(account.getBalance().add(request.getAmount()));

        return AccountMapper.toResponse(accountRepository.save(account));
    }

    @Override
    public AccountResponse withdraw(WithdrawRequest request) {

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(request.getAmount()));

        return AccountMapper.toResponse(accountRepository.save(account));
    }

    @Override
    public AccountResponse getAccountByNumber(String accountNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        return AccountMapper.toResponse(account);
    }
}