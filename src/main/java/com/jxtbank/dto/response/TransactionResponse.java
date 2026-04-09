package com.jxtbank.dto.response;

import com.jxtbank.entity.TransactionStatus;
import com.jxtbank.entity.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponse {

    private String fromAccount;
    private String toAccount;
    private BigDecimal amount;
    private TransactionType type;
    private TransactionStatus status;
    private LocalDateTime createdAt;
}