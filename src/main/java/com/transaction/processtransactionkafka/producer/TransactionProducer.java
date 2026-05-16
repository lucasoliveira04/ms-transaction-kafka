package com.transaction.processtransactionkafka.producer;

import com.transaction.processtransactionkafka.dto.TransactionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log4j2
public class TransactionProducer {

    private final KafkaTemplate<String, TransactionDTO> kafkaTemplate;

    public void send(TransactionDTO transaction) {
        kafkaTemplate.send("transactions", transaction);
        log.info("Enviado: {}", transaction);
    }
}
