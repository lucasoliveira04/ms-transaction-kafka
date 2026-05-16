package com.transaction.processtransactionkafka.consumer;

import com.transaction.processtransactionkafka.dto.TransactionDTO;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class TransactionConsumer {

    @KafkaListener(topics = "transactions", groupId = "transaction-group")
    public void consume(TransactionDTO transaction) {
        log.info("Recebido: {}", transaction);
    }
}
