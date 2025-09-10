package com.archita.services;
import com.archita.dto.ProviderRegistrationRequestDTO;
import com.archita.models.Provider;
import com.archita.repo.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProviderService {

    @Autowired
    private ProviderRepository providerRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Registration
    public Provider register(ProviderRegistrationRequestDTO dto) {
        // Check if email already exists
        if (providerRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        Provider provider = new Provider();
        provider.setName(dto.getName());
        provider.setEmail(dto.getEmail());
        provider.setPhone(dto.getPhone());
        provider.setPassword(passwordEncoder.encode(dto.getPassword())); // hash password
        provider.setSpecialization(dto.getSpecialization());
        provider.setDescription(dto.getDescription());
        provider.setLocation(dto.getLocation());

        return providerRepository.save(provider);
    }

    // Login
    public Optional<Provider> login(String email, String password) {
        Optional<Provider> providerOpt = providerRepository.findByEmail(email);

        if (providerOpt.isPresent() && passwordEncoder.matches(password, providerOpt.get().getPassword())) {
            return providerOpt;
        } else {
            return Optional.empty();
        }
    }
}
