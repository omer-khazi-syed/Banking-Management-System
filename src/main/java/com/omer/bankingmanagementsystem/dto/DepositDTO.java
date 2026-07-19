package com.omer.bankingmanagementsystem.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepositDTO {

    private String accountNumber;

    private BigDecimal amount;

}