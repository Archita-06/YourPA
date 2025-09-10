package com.archita.dto;


import java.time.LocalDate;
import java.time.LocalTime;

public class respo {
    private String requestId;
    private String clientId;
    private String providerId;
    private LocalDate date;
    private LocalTime preferredStart;
    private LocalTime preferredEnd;
    private String status;
    private String finalSlotId;

    // Getters & Setters
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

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

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFinalSlotId() { return finalSlotId; }
    public void setFinalSlotId(String finalSlotId) { this.finalSlotId = finalSlotId; }
}
