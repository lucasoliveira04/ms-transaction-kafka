package com.transaction.processtransactionkafka;

import com.transaction.processtransactionkafka.dto.TransactionDTO;
import com.transaction.processtransactionkafka.producer.TransactionProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.UUID;

@SpringBootApplication
@RequiredArgsConstructor
public class ProcessTransactionKafkaApplication implements CommandLineRunner {

    private final TransactionProducer producer;

    public static void main(String[] args) {
        SpringApplication.run(ProcessTransactionKafkaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        producer.send(new TransactionDTO(
                UUID.randomUUID().toString(),
                "lucas",
                "joao",
                new BigDecimal("100.00")
        ));
    }
}
