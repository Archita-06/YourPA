package com.archita.services;

import com.archita.dto.ClientRegistrationRequestDTO;
import com.archita.models.Client;
import com.archita.repo.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Registration
    public Client register(ClientRegistrationRequestDTO dto) {
        // Check if email already exists
        if (clientRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        Client client = new Client();
        client.setName(dto.getName());
        client.setEmail(dto.getEmail());
        client.setPhone(dto.getPhone());
        client.setPassword(passwordEncoder.encode(dto.getPassword())); // hash password
        client.setGender(dto.getGender());
        client.setDob(dto.getDob());

        return clientRepository.save(client);
    }

    // Login
    public Optional<Client> login(String email, String password) {
        Optional<Client> clientOpt = clientRepository.findByEmail(email);

        if (clientOpt.isPresent() && passwordEncoder.matches(password, clientOpt.get().getPassword())) {
            return clientOpt;
        } else {
            return Optional.empty();
        }
    }
}
