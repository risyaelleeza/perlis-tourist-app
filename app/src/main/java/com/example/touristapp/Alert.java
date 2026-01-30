package com.example.touristapp;

import com.google.firebase.database.IgnoreExtraProperties;

@IgnoreExtraProperties
public class Alert {
    private String title;
    private String level;
    private String description;
    private String location;
    private String date;

    public Alert() {}

    public Alert(String title, String level, String description, String location, String date) {
        this.title = title;
        this.level = level;
        this.description = description;
        this.location = location;
        this.date = date;
    }

    public String getTitle() { return title; }
    public String getLevel() { return level; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public String getDate() { return date; }

    public void setTitle(String title) { this.title = title; }
    public void setLevel(String level) { this.level = level; }
    public void setDescription(String description) { this.description = description; }
    public void setLocation(String location) { this.location = location; }
    public void setDate(String date) { this.date = date; }
}