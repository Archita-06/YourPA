package com.archita.controllers;

import com.archita.dto.GenerateSlotsRequestDTO;
import com.archita.models.Schedule;
import com.archita.repo.ScheduleRepository;
import com.archita.services.SlotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/yourpa/schedules")
public class ScheduleController {

    private final ScheduleRepository scheduleRepository;
    private final SlotService slotService;

    public ScheduleController(ScheduleRepository scheduleRepository, SlotService slotService) {
        this.scheduleRepository = scheduleRepository;
        this.slotService = slotService;
    }

    // 1️⃣ Create a schedule for a provider
    @PostMapping("/create")
    public ResponseEntity<Schedule> createSchedule(@RequestBody Schedule schedule) {
        Schedule savedSchedule = scheduleRepository.save(schedule);
        return ResponseEntity.ok(savedSchedule);
    }

    // 2️⃣ Get all schedules
    @GetMapping("/all")
    public ResponseEntity<List<Schedule>> getAllSchedules() {
        return ResponseEntity.ok(scheduleRepository.findAll());
    }

    // 3️⃣ Get schedule for a specific provider
    @GetMapping("/provider/{providerId}")
    public ResponseEntity<Schedule> getSchedule(@PathVariable String providerId) {
        return scheduleRepository.findByProviderId(providerId)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RuntimeException("Schedule not found for provider"));
    }

    // 4️⃣ Pre-generate slots for a date
 // 4️⃣ Pre-generate slots for a date
    @PostMapping("/generateSlots")
    public ResponseEntity<String> generateSlots(@RequestBody GenerateSlotsRequestDTO request) {
        slotService.generateSlotsIfMissing(
                request.getProviderId(),
                java.time.LocalDate.parse(request.getDate())
        );
        return ResponseEntity.ok("Slots generated successfully for " + request.getDate());
    }

}
