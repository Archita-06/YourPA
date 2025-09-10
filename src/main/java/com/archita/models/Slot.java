package com.archita.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalTime;

@Document(collection = "slots")

public class Slot {
    @Id
    private String slotId;

    private String scheduleId;  // reference to schedule
    private String providerId;  // reference to provider
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String status;    
    
    public Slot() {
    }

    // ✅ All-args constructor
    public Slot(String slotId, String scheduleId, String providerId,
                LocalDate date, LocalTime startTime, LocalTime endTime, String status) {
        this.slotId = slotId;
        this.scheduleId = scheduleId;
        this.providerId = providerId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }
    
    // Available / Booked / Blocked / Pending
	public String getScheduleId() {
		return scheduleId;
	}
	public void setScheduleId(String scheduleId) {
		this.scheduleId = scheduleId;
	}
	public String getProviderId() {
		return providerId;
	}
	public void setProviderId(String providerId) {
		this.providerId = providerId;
	}
	public LocalTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}
	public LocalTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getSlotId() {
		// TODO Auto-generated method stub
		return slotId;
	}
}
