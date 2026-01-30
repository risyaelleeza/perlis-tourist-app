package com.example.touristapp;

import java.io.Serializable;

public class Destination implements Serializable {

    // Basic Info
    private String name;
    private String location;
    private String category;
    private String rating;
    private String about;

    // Location
    private double latitude;
    private double longitude;

    // Detail Info
    private String bring;
    private String rules;
    private String buy;

    private String attract1;
    private String attract2;
    private String attract3;
    private String attract4;

    private String ticket;

    // Infrastructure
    private String roadStatus;
    private String facilityStatus;
    private String networkStatus;

    // Visitor Info
    private String openingHours;
    private String contact;

    // Image
    private int imageResId;
    private String imageName;

    // Favorite
    private boolean isSaved;

    public Destination(String name, String location, String category, String rating, String attract1, String attract2, String attract3, String attract4, String ticket,
                       double latitude, double longitude,
                       String about, String bring, String rules, String buy,
                       String roadStatus, String facilityStatus, String networkStatus,
                       String openingHours, String contact,
                       int imageResId, String imageName) {

        this.name = name;
        this.location = location;
        this.category = category;
        this.rating = rating;
        this.attract1 = attract1;
        this.attract2 = attract2;
        this.attract3 = attract3;
        this.attract4 = attract4;
        this.ticket = ticket;
        this.latitude = latitude;
        this.longitude = longitude;
        this.about = about;
        this.bring = bring;
        this.rules = rules;
        this.buy = buy;
        this.roadStatus = roadStatus;
        this.facilityStatus = facilityStatus;
        this.networkStatus = networkStatus;
        this.openingHours = openingHours;
        this.contact = contact;
        this.imageResId = imageResId;
        this.imageName = imageName;
        this.isSaved = false;
    }

    // ===== Getters =====

    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getCategory() { return category; }
    public String getRating() { return rating; }
    public String getAttract1() { return attract1; }
    public String getAttract2() { return attract2; }
    public String getAttract3() { return attract3; }
    public String getAttract4() { return attract4; }
    public String getTicket() { return ticket; }

    public String getAbout() { return about; }

    public String getBring() { return bring; }
    public String getRules() { return rules; }
    public String getBuy() { return buy; }

    public String getRoadStatus() { return roadStatus; }
    public String getFacilityStatus() { return facilityStatus; }
    public String getNetworkStatus() { return networkStatus; }

    public String getOpeningHours() { return openingHours; }
    public String getContact() { return contact; }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }

    public int getImageResId() { return imageResId; }
    public String getImageName() { return imageName; }

    // Favorite Logic
    public boolean isSaved() { return isSaved; }
    public void setSaved(boolean saved) { isSaved = saved; }
}
