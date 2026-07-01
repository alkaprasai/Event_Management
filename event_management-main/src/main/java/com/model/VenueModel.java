package com.model;
//
public class VenueModel {

    // Venue details
    private int venueId;
    private String venueName;
    private String venueLocation;
    private int capacity;
    private String venueType;
    private String contactNumber;
    private String venueImage;
    private String status;
    private double venueCharge;
    private String description;
    private String features;


    // Venue getters and setters

    public int getVenueId() { return venueId; }
    public void setVenueId(int venueId) { this.venueId = venueId; }

    public String getVenueName() { return venueName; }
    public void setVenueName(String venueName) { this.venueName = venueName; }

    public String getVenueLocation() { return venueLocation; }
    public void setVenueLocation(String venueLocation) { this.venueLocation = venueLocation; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getVenueType() { return venueType; }
    public void setVenueType(String venueType) { this.venueType = venueType; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getVenueImage() { return venueImage; }
    public void setVenueImage(String venueImage) { this.venueImage = venueImage; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getVenueCharge() { return venueCharge; }
    public void setVenueCharge(double venueCharge) { this.venueCharge = venueCharge; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFeatures() { return features; }
    public void setFeatures(String features) { this.features = features; }
}