package com.example.banqueservice.dao;

import com.example.banqueservice.entities.TypeTransaction;
import lombok.Data;

import java.util.Date;

@Data
public class TransactionRequest {
    private Long compteId;
    private Double montant;
    private Date date;
    private TypeTransaction type;
}
