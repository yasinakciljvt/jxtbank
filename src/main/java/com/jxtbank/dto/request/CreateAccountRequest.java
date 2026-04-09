package com.jxtbank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAccountRequest {

    @NotNull(message = "UserId is required")
    private Long userId;

    @NotBlank(message = "Currency is required")
    private String currency;
}