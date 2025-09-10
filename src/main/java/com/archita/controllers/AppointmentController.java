package com.archita.controllers;

import com.archita.dto.AppointmentRequestDTO;
import com.archita.models.AppointmentRequest;
import com.archita.services.AppointmentService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/yourpa/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // 1️⃣ Client creates appointment request
    @PostMapping("/request")
    public AppointmentRequest createRequest(@RequestBody AppointmentRequestDTO dto) {
        return appointmentService.createRequest(
                dto.getClientId(),
                dto.getProviderId(),
                dto.getDate(),
                dto.getPreferredStart(),
                dto.getPreferredEnd()
        );
    }

    // 2️⃣ Provider approves a request by assigning a slot
    @PutMapping("/approve/{requestId}")
    public AppointmentRequest approveRequest(@PathVariable String requestId,
                                             @RequestParam String slotId) {
        return appointmentService.approveRequest(requestId, slotId);
    }

    // 3️⃣ Provider rejects a request
    @PutMapping("/reject/{requestId}")
    public AppointmentRequest rejectRequest(@PathVariable String requestId) {
        return appointmentService.rejectRequest(requestId);
    }

    // 4️⃣ Get all requests for a provider
    @GetMapping("/provider/{providerId}")
    public List<AppointmentRequest> getRequestsForProvider(@PathVariable String providerId) {
        return appointmentService.getRequestsForProvider(providerId);
    }

    // 5️⃣ Get all requests for a client
    @GetMapping("/client/{clientId}")
    public List<AppointmentRequest> getRequestsForClient(@PathVariable String clientId) {
        return appointmentService.getRequestsForClient(clientId);
    }
}
