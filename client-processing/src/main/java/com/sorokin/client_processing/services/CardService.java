package com.sorokin.client_processing.services;

import com.sorokin.client_processing.DTO.CardCreationEvent;
import com.sorokin.client_processing.DTO.CardOpenResponse;
import com.sorokin.client_processing.config.MessageTemplates;
import com.sorokin.client_processing.kafka.producers.CardCreationProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
@Slf4j
public class CardService {

    private final CardCreationProducer cardCreationProducer;
    private final MessageTemplates messageTemplates;

    public CardOpenResponse createCard(String clientId, String paymentSystem) {
        CardOpenResponse cardOpenResponse = new CardOpenResponse();
        try {
            var event = createCardCreationEvent(clientId, paymentSystem);
            cardCreationProducer.sendToKafka(event);
            cardOpenResponse.setResponse(messageTemplates.get("card-creation-processing"));
            log.info("01_CREATION_EVENT_03: {}, {}", "CardCreationEvent is sent", event);
        } catch (Exception e) {
            log.error("01_CREATION_EVENT_02: {}, {}", "Error sending message to kafka", e.getMessage());
            cardOpenResponse.setResponse(messageTemplates.get("card-creation-failed"));
        }
        return cardOpenResponse;
    }

    private CardCreationEvent createCardCreationEvent(String clientId, String paymentSystem) {
        return new CardCreationEvent(
                clientId,
                paymentSystem,
                LocalDate.now().toString()
        );
    }
}
