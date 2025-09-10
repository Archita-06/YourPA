package com.archita.controllers;

import com.archita.dto.*;
import com.archita.models.Client;
import com.archita.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/yourpa/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    // Registration
    @PostMapping("/register")
    public ClientRegistrationResponseDTO registerClient(@RequestBody ClientRegistrationRequestDTO dto) {
        ClientRegistrationResponseDTO response = new ClientRegistrationResponseDTO();

        try {
            Client savedClient = clientService.register(dto);

            response.setClientId(savedClient.getClientId());
            response.setName(savedClient.getName());
            response.setEmail(savedClient.getEmail());
            response.setPhone(savedClient.getPhone());
            response.setGender(savedClient.getGender());
            response.setDob(savedClient.getDob());
            response.setMessage("Registration successful");
        } catch (RuntimeException e) {
            response.setMessage(e.getMessage()); // "Email already registered"
        }

        return response;
    }

    // Login
    @PostMapping("/login")
    public ClientLoginResponseDTO loginClient(@RequestBody ClientLoginRequestDTO dto) {
        ClientLoginResponseDTO response = new ClientLoginResponseDTO();
        Optional<Client> clientOpt = clientService.login(dto.getEmail(), dto.getPassword());

        if (clientOpt.isPresent()) {
            Client client = clientOpt.get();
            response.setClientId(client.getClientId());
            response.setName(client.getName());
            response.setEmail(client.getEmail());
            response.setMessage("Login successful");
        } else {
            response.setMessage("Invalid credentials");
        }

        return response;
    }
}
