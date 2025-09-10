package com.archita.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "appointmentRequests")
@Data @NoArgsConstructor @AllArgsConstructor
public class AppointmentRequest {
    @Id
    private String requestId;

    private String clientId;
    private String providerId;

    private LocalDate date;
    private LocalTime preferredStart; // e.g., 12:00
    private LocalTime preferredEnd;   // e.g., 15:00

    private String status; // Pending / Accepted / Declined
    private String finalSlotId; // set once provider accepts
    private LocalDateTime createdAt;
    
    
	public String getRequestId() {
		return requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getClientId() {
		return clientId;
	}
	public void setClientId(String clientId) {
		this.clientId = clientId;
	}
	public String getProviderId() {
		return providerId;
	}
	public void setProviderId(String providerId) {
		this.providerId = providerId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public LocalTime getPreferredStart() {
		return preferredStart;
	}
	public void setPreferredStart(LocalTime preferredStart) {
		this.preferredStart = preferredStart;
	}
	public LocalTime getPreferredEnd() {
		return preferredEnd;
	}
	public void setPreferredEnd(LocalTime preferredEnd) {
		this.preferredEnd = preferredEnd;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getFinalSlotId() {
		return finalSlotId;
	}
	public void setFinalSlotId(String finalSlotId) {
		this.finalSlotId = finalSlotId;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}
