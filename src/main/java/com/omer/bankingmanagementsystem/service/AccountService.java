package com.omer.bankingmanagementsystem.service;

import com.omer.bankingmanagementsystem.dto.AccountDTO;

import java.util.List;

public interface AccountService {

    AccountDTO createAccount(AccountDTO accountDTO);

    List<AccountDTO> getAllAccounts();

    AccountDTO getAccountById(Long id);

    AccountDTO updateAccount(Long id, AccountDTO accountDTO);

    void deleteAccount(Long id);
}