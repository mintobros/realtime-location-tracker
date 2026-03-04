package com.example.model;

import lombok.Data;

@Data
public class LocationData {
    private double latitude;
    private double longitude;
    private long timestamp;
    private String deviceId;

    // Getters and setters
}

