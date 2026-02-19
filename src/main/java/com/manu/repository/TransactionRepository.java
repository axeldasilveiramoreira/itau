package com.manu.repository;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import com.manu.dto.TransactionRequestDTO;

public class TransactionRepository {

    private final Queue<TransactionRequestDTO> listaDTO = new ConcurrentLinkedQueue<>();

    public void add(TransactionRequestDTO dto) {
        listaDTO.add(dto);        
    }

    public void clear() {
        listaDTO.clear();
    }

}