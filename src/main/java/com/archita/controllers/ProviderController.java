package com.archita.controllers;
import com.archita.dto.*;
import com.archita.models.Provider;
import com.archita.services.ProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/yourpa/providers")
public class ProviderController {

    @Autowired
    private ProviderService providerService;

    // Registration
    @PostMapping("/register")
    public ProviderRegistrationResponseDTO registerProvider(@RequestBody ProviderRegistrationRequestDTO dto) {
        ProviderRegistrationResponseDTO response = new ProviderRegistrationResponseDTO();

        try {
            Provider savedProvider = providerService.register(dto);

            response.setProviderId(savedProvider.getProviderId());
            response.setName(savedProvider.getName());
            response.setEmail(savedProvider.getEmail());
            response.setPhone(savedProvider.getPhone());
            response.setSpecialization(savedProvider.getSpecialization());
            response.setDescription(savedProvider.getDescription());
            response.setLocation(savedProvider.getLocation());
            response.setMessage("Registration successful");
        } catch (RuntimeException e) {
            response.setMessage(e.getMessage()); // e.g. "Email already registered"
        }

        return response;
    }

    // Login
    @PostMapping("/login")
    public ProviderLoginResponseDTO loginProvider(@RequestBody ProviderLoginRequestDTO dto) {
        ProviderLoginResponseDTO response = new ProviderLoginResponseDTO();
        Optional<Provider> providerOpt = providerService.login(dto.getEmail(), dto.getPassword());

        if (providerOpt.isPresent()) {
            Provider provider = providerOpt.get();
            response.setProviderId(provider.getProviderId());
            response.setName(provider.getName());
            response.setEmail(provider.getEmail());
            response.setSpecialization(provider.getSpecialization());
            response.setLocation(provider.getLocation());
            response.setMessage("Login successful");
        } else {
            response.setMessage("Invalid credentials");
        }

        return response;
    }
}
