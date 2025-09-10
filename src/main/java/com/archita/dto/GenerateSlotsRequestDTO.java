package com.archita.dto;

public class GenerateSlotsRequestDTO {
    private String providerId;
    private String date; // format: YYYY-MM-DD

    public String getProviderId() {
        return providerId;
    }
    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
}
