package com.archita.models;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalTime;


@Document(collection = "schedules")
@Data @NoArgsConstructor @AllArgsConstructor
public class Schedule {
    @Id
    private String scheduleId;
    private String providerId;

    private LocalTime openingTime;
    private LocalTime closingTime;
    private LocalTime lunchStart;
    private LocalTime lunchEnd;
    private Integer slotDuration; 
    
    // in minutes
    
    public String getScheduleId() {
    	return scheduleId;
    	}
	public String getProviderId() {
		return providerId;
	}
	public void setProviderId(String providerId) {
		this.providerId = providerId;
	}
	public LocalTime getOpeningTime() {
		return openingTime;
	}
	public void setOpeningTime(LocalTime openingTime) {
		this.openingTime = openingTime;
	}
	public LocalTime getClosingTime() {
		return closingTime;
	}
	public void setClosingTime(LocalTime closingTime) {
		this.closingTime = closingTime;
	}
	public LocalTime getLunchStart() {
		return lunchStart;
	}
	public void setLunchStart(LocalTime lunchStart) {
		this.lunchStart = lunchStart;
	}
	public LocalTime getLunchEnd() {
		return lunchEnd;
	}
	public void setLunchEnd(LocalTime lunchEnd) {
		this.lunchEnd = lunchEnd;
	}
	public Integer getSlotDuration() {
		return slotDuration;
	}
	public void setSlotDuration(Integer slotDuration) {
		this.slotDuration = slotDuration;
	}
}
