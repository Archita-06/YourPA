package com.archita.repo;

import com.archita.models.Provider;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProviderRepository extends MongoRepository<Provider, String> {
    Optional <Provider> findByEmail(String email);
}
