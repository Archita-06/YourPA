package com.archita.dto;


import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentRequestDTO {
    private String clientId;
    private String providerId;
    private LocalDate date;
    private LocalTime preferredStart;
    private LocalTime preferredEnd;

    // Getters & Setters
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public String getProviderId() { return providerId; }
    public void setProviderId(String providerId) { this.providerId = providerId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getPreferredStart() { return preferredStart; }
    public void setPreferredStart(LocalTime preferredStart) { this.preferredStart = preferredStart; }

    public LocalTime getPreferredEnd() { return preferredEnd; }
    public void setPreferredEnd(LocalTime preferredEnd) { this.preferredEnd = preferredEnd; }
}

