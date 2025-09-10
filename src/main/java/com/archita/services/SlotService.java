package com.archita.services;


import com.archita.models.Schedule;
import com.archita.models.Slot;
import com.archita.repo.ScheduleRepository;
import com.archita.repo.SlotRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SlotService {

    private final SlotRepository slotRepository;
    private final ScheduleRepository scheduleRepository;

    public SlotService(SlotRepository slotRepository, ScheduleRepository scheduleRepository) {
        this.slotRepository = slotRepository;
        this.scheduleRepository = scheduleRepository;
    }

    // Generate slots for a given provider & date if not already generated
    public List<Slot> generateSlotsIfMissing(String providerId, LocalDate date) {
        List<Slot> existing = slotRepository.findByProviderIdAndDate(providerId, date);
        if (!existing.isEmpty()) {
            return existing;
        }

        Schedule schedule = scheduleRepository.findByProviderId(providerId)
                .orElseThrow(() -> new RuntimeException("No schedule found for provider"));

        List<Slot> generated = new ArrayList<>();
        LocalTime current = schedule.getOpeningTime();
        while (current.plusMinutes(schedule.getSlotDuration())
                      .isBefore(schedule.getClosingTime()) ||
               current.plusMinutes(schedule.getSlotDuration())
                      .equals(schedule.getClosingTime())) {

            // Skip lunch
            if (schedule.getLunchStart() != null && schedule.getLunchEnd() != null &&
                !current.isBefore(schedule.getLunchStart()) &&
                 current.isBefore(schedule.getLunchEnd())) {
                current = schedule.getLunchEnd();
                continue;
            }

            Slot slot = new Slot(
                null, // slotId auto-generated
                schedule.getScheduleId(),
                providerId,
                date,
                current,
                current.plusMinutes(schedule.getSlotDuration()),
                "Available"
            );
            generated.add(slot);
            current = current.plusMinutes(schedule.getSlotDuration());
        }

        return slotRepository.saveAll(generated);
    }

    // Get available slots for provider in a time range
    public List<Slot> getAvailableSlots(String providerId, LocalDate date,
                                        LocalTime start, LocalTime end) {
        return slotRepository.findByProviderIdAndDateAndStatus(providerId, date, "Available")
                .stream()
                .filter(slot -> !slot.getStartTime().isBefore(start) &&
                                !slot.getEndTime().isAfter(end))
                .collect(Collectors.toList());
    }
 // Get all available slots for a provider on a given date
    public List<Slot> getAvailableSlots(String providerId, LocalDate date) {
        return slotRepository.findByProviderIdAndDateAndStatus(providerId, date, "Available");
    }


    // Update slot status (Available → Booked / Blocked / Pending)
    public Slot updateSlotStatus(String slotId, String status) {
        Slot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
        slot.setStatus(status);
        return slotRepository.save(slot);
    }

    // Block multiple slots
    public void blockSlots(List<String> slotIds) {
        for (String id : slotIds) {
            updateSlotStatus(id, "Blocked");
        }
    }
    
 // Get all slots (regardless of status) for a provider on a given date
    public List<Slot> getAllSlotsByProviderAndDate(String providerId, LocalDate date) {
        return slotRepository.findByProviderIdAndDate(providerId, date);
    }
    
    


}

