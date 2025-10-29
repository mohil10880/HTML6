package com.example.txnsystem.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class TransferRequest {
    private Long fromAccountId;
    private Long toAccountId;
    private double amount;
}
