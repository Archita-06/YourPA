package com.archita.repo;

import com.archita.models.AppointmentRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRequestRepository extends MongoRepository<AppointmentRequest, String> {
    List<AppointmentRequest> findByProviderIdAndStatus(String providerId, String status);
    List<AppointmentRequest> findByClientId(String clientId);
    List<AppointmentRequest> findByProviderId(String providerId);

}
