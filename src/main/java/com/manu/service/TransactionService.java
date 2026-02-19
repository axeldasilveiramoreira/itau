package com.manu.service;

import org.springframework.stereotype.Service;

import com.manu.dto.TransactionRequestDTO;
import com.manu.repository.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    

      
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void addTransaction(TransactionRequestDTO dto) {
        transactionRepository.add(dto);
    }

    public void clearTransactions() {
        transactionRepository.clear();
    } 


        
}


