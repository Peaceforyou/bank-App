package com.sorokin.client_processing.services;

import com.sorokin.client_processing.DTO.ClientRegistrationRequest;
import com.sorokin.client_processing.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final ClientService clientService;
    private final UserService userService;

    @Transactional
    public void registerClient(ClientRegistrationRequest request) {
        try {
            User user = userService.registerUser(request.getLogin(), request.getPassword(), request.getEmail());
            clientService.registerClient(request, user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
