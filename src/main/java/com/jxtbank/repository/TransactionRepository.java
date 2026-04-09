package com.jxtbank.repository;

import com.jxtbank.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByFromAccount_Id(Long accountId);

    List<Transaction> findByToAccount_Id(Long accountId);
}