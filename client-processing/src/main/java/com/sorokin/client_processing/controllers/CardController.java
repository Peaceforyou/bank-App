package com.sorokin.client_processing.controllers;


import com.sorokin.client_processing.DTO.CardOpenRequest;
import com.sorokin.client_processing.DTO.CardOpenResponse;
import com.sorokin.client_processing.services.CardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api/cards")
@RequiredArgsConstructor
@Slf4j
public class CardController {

    private final CardService cardService;

    @PostMapping()
    public ResponseEntity<CardOpenResponse> createCard(@RequestBody CardOpenRequest request) {
        return ResponseEntity.ok(cardService.createCard(request.getClientId(), request.getPaymentSystem()));
    }
}
