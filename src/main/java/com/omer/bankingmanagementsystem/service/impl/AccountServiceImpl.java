package com.omer.bankingmanagementsystem.service.impl;

import com.omer.bankingmanagementsystem.dto.AccountDTO;
import com.omer.bankingmanagementsystem.entity.AccountEntity;
import com.omer.bankingmanagementsystem.entity.CustomerEntity;
import com.omer.bankingmanagementsystem.exception.ResourceNotFoundException;
import com.omer.bankingmanagementsystem.repository.AccountRepository;
import com.omer.bankingmanagementsystem.repository.CustomerRepository;
import com.omer.bankingmanagementsystem.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    @Override
    public AccountDTO createAccount(AccountDTO accountDTO) {

        CustomerEntity customer = customerRepository.findById(accountDTO.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer Not Found"));

        AccountEntity account = modelMapper.map(accountDTO, AccountEntity.class);
        account.setCustomer(customer);

        AccountEntity savedAccount = accountRepository.save(account);

        AccountDTO dto = modelMapper.map(savedAccount, AccountDTO.class);
        dto.setCustomerId(customer.getId());

        return dto;
    }

    @Override
    public List<AccountDTO> getAllAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(account -> {
                    AccountDTO dto = modelMapper.map(account, AccountDTO.class);
                    dto.setCustomerId(account.getCustomer().getId());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public AccountDTO getAccountById(Long id) {

        AccountEntity account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account Not Found"));

        AccountDTO dto = modelMapper.map(account, AccountDTO.class);
        dto.setCustomerId(account.getCustomer().getId());

        return dto;
    }

    @Override
    public AccountDTO updateAccount(Long id, AccountDTO accountDTO) {

        AccountEntity account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account Not Found"));

        CustomerEntity customer = customerRepository.findById(accountDTO.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer Not Found"));

        account.setAccountNumber(accountDTO.getAccountNumber());
        account.setAccountType(accountDTO.getAccountType());
        account.setBalance(accountDTO.getBalance());
        account.setCustomer(customer);

        AccountEntity updatedAccount = accountRepository.save(account);

        AccountDTO dto = modelMapper.map(updatedAccount, AccountDTO.class);
        dto.setCustomerId(customer.getId());

        return dto;
    }

    @Override
    public void deleteAccount(Long id) {

        AccountEntity account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account Not Found"));

        accountRepository.delete(account);
    }
}