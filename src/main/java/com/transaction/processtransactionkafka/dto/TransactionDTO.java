package com.transaction.processtransactionkafka.dto;

import java.math.BigDecimal;

public record TransactionDTO(
        String id,
        String sender,
        String receiver,
        BigDecimal amount
) {}