package com.omer.bankingmanagementsystem.service.impl;

import com.omer.bankingmanagementsystem.dto.TransactionDTO;
import com.omer.bankingmanagementsystem.entity.AccountEntity;
import com.omer.bankingmanagementsystem.entity.TransactionEntity;
import com.omer.bankingmanagementsystem.exception.ResourceNotFoundException;
import com.omer.bankingmanagementsystem.repository.AccountRepository;
import com.omer.bankingmanagementsystem.repository.TransactionRepository;
import com.omer.bankingmanagementsystem.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final ModelMapper modelMapper;

    @Override
    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {

        AccountEntity account = accountRepository.findById(transactionDTO.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account Not Found"));

        TransactionEntity transaction = modelMapper.map(transactionDTO, TransactionEntity.class);

        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setAccount(account);

        TransactionEntity savedTransaction = transactionRepository.save(transaction);

        TransactionDTO dto = modelMapper.map(savedTransaction, TransactionDTO.class);
        dto.setAccountId(account.getId());

        return dto;
    }

    @Override
    public List<TransactionDTO> getAllTransactions() {

        return transactionRepository.findAll()
                .stream()
                .map(transaction -> {
                    TransactionDTO dto = modelMapper.map(transaction, TransactionDTO.class);
                    dto.setAccountId(transaction.getAccount().getId());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public TransactionDTO getTransactionById(Long id) {

        TransactionEntity transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction Not Found"));

        TransactionDTO dto = modelMapper.map(transaction, TransactionDTO.class);
        dto.setAccountId(transaction.getAccount().getId());

        return dto;
    }

    @Override
    public TransactionDTO updateTransaction(Long id, TransactionDTO transactionDTO) {

        TransactionEntity transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction Not Found"));

        AccountEntity account = accountRepository.findById(transactionDTO.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account Not Found"));

        transaction.setTransactionType(transactionDTO.getTransactionType());
        transaction.setAmount(transactionDTO.getAmount());
        transaction.setAccount(account);

        TransactionEntity updatedTransaction = transactionRepository.save(transaction);

        TransactionDTO dto = modelMapper.map(updatedTransaction, TransactionDTO.class);
        dto.setAccountId(account.getId());

        return dto;
    }

    @Override
    public void deleteTransaction(Long id) {

        TransactionEntity transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction Not Found"));

        transactionRepository.delete(transaction);
    }
}