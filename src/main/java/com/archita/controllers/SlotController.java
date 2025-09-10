package com.archita.controllers;

import org.springframework.web.bind.annotation.*;

import com.archita.dto.BlockDateRequestDTO;
import com.archita.models.Slot;
import com.archita.services.SlotService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/yourpa/slots")
public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    // 1️⃣ Block multiple slots by IDs
    @PostMapping("/block")
    public String blockSlots(@RequestBody List<String> slotIds) {
        slotService.blockSlots(slotIds);
        return "Slots blocked successfully";
    }

    // 2️⃣ Block slots for a provider on a given date
    @PostMapping("/block/date")
    public String blockSlotsByDate(@RequestBody BlockDateRequestDTO request) {
        LocalDate localDate = LocalDate.parse(request.getDate());

        // 1️⃣ Get all available slots for this provider & date
        List<String> slotIds = slotService.getAvailableSlots(request.getProviderId(), localDate)
                                          .stream()
                                          .map(slot -> slot.getSlotId())
                                          .toList();

        // 2️⃣ Block all these slots
        slotService.blockSlots(slotIds);

        return "All slots for " + request.getDate() + " blocked successfully";
    }

 // 3️⃣ Get all slots with their status for a given provider and date
    @GetMapping("/all")
    public List<Slot> getAllSlots(@RequestParam String providerId,
                                  @RequestParam String date) {
        LocalDate localDate = LocalDate.parse(date);
        return slotService.getAllSlotsByProviderAndDate(providerId, localDate);
    }
    
 // 4️⃣ Update slot status (Available, Blocked, Booked, etc.)
    @PutMapping("/{slotId}/status")
    public String updateSlotStatus(@PathVariable String slotId,
                                   @RequestBody Map<String, String> body) {
        String status = body.get("status");  // Extract the actual status
        slotService.updateSlotStatus(slotId, status);
        return "Slot " + slotId + " status updated to " + status;
    }
    
    @GetMapping("/available")
    public List<Slot> getAvailableSlots(@RequestParam String providerId,
                                        @RequestParam String date) {
        return slotService.getAvailableSlots(providerId, LocalDate.parse(date));
    }




}
