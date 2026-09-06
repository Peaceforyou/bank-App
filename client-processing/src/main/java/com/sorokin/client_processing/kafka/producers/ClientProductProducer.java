package com.sorokin.client_processing.kafka.producers;

import com.sorokin.client_processing.DTO.ClientProductEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class ClientProductProducer {

    private final KafkaTemplate<String, ClientProductEvent> kafkaTemplate;

    public void send(ClientProductEvent clientProductEvent) {
        try {
            kafkaTemplate.send(clientProductEvent.getProductKey().getTopic(), clientProductEvent);
            log.info("01_CLIENT_PRODUCT_01: Event is sent to topic: {}", clientProductEvent);
        } catch (Exception e) {
            log.error("01_CLIENT_PRODUCT_02: Failed while sending event to topic: {}", e.getMessage());
        }
    }


}