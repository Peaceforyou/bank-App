package com.sorokin.client_processing.kafka.producers;

import com.sorokin.client_processing.DTO.CardCreationEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class CardCreationProducer {

    @Qualifier("cardKafkaTemplate")
    private final KafkaTemplate<String, CardCreationEvent> kafkaTemplate;

    public void sendToKafka(CardCreationEvent cardCreationEvent) {
       kafkaTemplate.send("key", cardCreationEvent);
    }
}

