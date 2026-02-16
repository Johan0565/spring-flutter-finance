package com.example.FinApp.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionRequest {
    @NotNull(message = "Сумма обязательна")
    @Positive(message = "Сумма должна быть больше нуля")
    private BigDecimal amount;

    @NotNull(message = "Нужно указать ID счета")
    private Long accountId;

    @NotNull(message = "Нужно указать ID категории")
    private Long categoryId;

    private String comment;
}
