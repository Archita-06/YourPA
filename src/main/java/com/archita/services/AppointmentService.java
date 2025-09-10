package com.archita.services;

import com.archita.models.AppointmentRequest;
import com.archita.repo.AppointmentRequestRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRequestRepository appointmentRepo;
    private final SlotService slotService;

    public AppointmentService(AppointmentRequestRepository appointmentRepo, SlotService slotService) {
        this.appointmentRepo = appointmentRepo;
        this.slotService = slotService;
    }

    // 1️⃣ Create appointment request
    public AppointmentRequest createRequest(String clientId, String providerId,
                                            java.time.LocalDate date,
                                            java.time.LocalTime preferredStart,
                                            java.time.LocalTime preferredEnd) {
        AppointmentRequest request = new AppointmentRequest();
        request.setClientId(clientId);
        request.setProviderId(providerId);
        request.setDate(date);
        request.setPreferredStart(preferredStart);
        request.setPreferredEnd(preferredEnd);
        request.setStatus("Pending");
        request.setCreatedAt(LocalDateTime.now());

        // Generate slots if missing (Hybrid approach)
        slotService.generateSlotsIfMissing(providerId, date);

        return appointmentRepo.save(request);
    }

    // 2️⃣ Approve request by assigning slot
 // 2️⃣ Approve request by assigning slot
    public AppointmentRequest approveRequest(String requestId, String slotId) {
        // 1️⃣ Fetch appointment request
        AppointmentRequest request = appointmentRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // 2️⃣ Update request status & assign final slot
        request.setStatus("Accepted");
        request.setFinalSlotId(slotId);
        appointmentRepo.save(request);

        // 3️⃣ Update the slot status to Booked using SlotService
        slotService.updateSlotStatus(slotId, "Booked");

        return request;
    }



    // 3️⃣ Reject request
    public AppointmentRequest rejectRequest(String requestId) {
        AppointmentRequest request = appointmentRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setStatus("Declined");
        return appointmentRepo.save(request);
    }

    // 4️⃣ Get requests for a provider
    public List<AppointmentRequest> getRequestsForProvider(String providerId) {
        return appointmentRepo.findByProviderId(providerId);
    }
 


    // 5️⃣ Get requests for a client
    public List<AppointmentRequest> getRequestsForClient(String clientId) {
        return appointmentRepo.findByClientId(clientId);
    }
}
