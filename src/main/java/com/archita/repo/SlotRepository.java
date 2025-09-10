package com.archita.repo;

import com.archita.models.Slot;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface SlotRepository extends MongoRepository<Slot, String> {
    List<Slot> findByProviderIdAndDate(String providerId, LocalDate date);
    List<Slot> findByProviderIdAndDateAndStatus(String providerId, LocalDate date, String status);
}
