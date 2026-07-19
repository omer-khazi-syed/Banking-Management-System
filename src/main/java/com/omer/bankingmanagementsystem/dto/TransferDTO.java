package com.omer.bankingmanagementsystem.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferDTO {

    private String fromAccount;

    private String toAccount;

    private BigDecimal amount;

}