package com.omer.bankingmanagementsystem.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionDTO {

    private Long id;

    private String transactionType;

    private Double amount;

    private Long accountId;
}