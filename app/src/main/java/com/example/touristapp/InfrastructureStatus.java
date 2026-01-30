package com.example.touristapp;

public class InfrastructureStatus {
    private String facilityName;
    private String locationName;
    private String status;
    private String lastUpdated;

    // Constructor to initialize facility status data
    public InfrastructureStatus(String facilityName, String locationName, String status, String lastUpdated) {
        this.facilityName = facilityName;
        this.locationName = locationName;
        this.status = status;
        this.lastUpdated = lastUpdated;
    }

    // Getters for the Adapter to display data
    public String getFacilityName() {
        return facilityName;
    }

    public String getLocationName() {
        return locationName;
    }

    public String getStatus() {
        return status;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }
}