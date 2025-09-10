package com.archita.services;

import com.archita.models.Schedule;
import com.archita.repo.ScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    // Create / Update Schedule
    public Schedule saveSchedule(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    // Get schedule by id
    public Schedule getScheduleById(String scheduleId) {
        return scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));
    }

    // Get schedule by providerId
    public Schedule getScheduleByProviderId(String providerId) {
        return scheduleRepository.findByProviderId(providerId)
                .orElseThrow(() -> new RuntimeException("Schedule not found for provider: " + providerId));
    }

    // Get all schedules (in case of multiple providers)
    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    // Delete schedule
    public void deleteSchedule(String scheduleId) {
        if (!scheduleRepository.existsById(scheduleId)) {
            throw new RuntimeException("Schedule not found to delete");
        }
        scheduleRepository.deleteById(scheduleId);
    }
}
