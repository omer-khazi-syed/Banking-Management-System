package com.omer.bankingmanagementsystem.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDTO {

    private Long id;

    private String accountNumber;

    private String accountType;

    private Double balance;

    private Long customerId;
}