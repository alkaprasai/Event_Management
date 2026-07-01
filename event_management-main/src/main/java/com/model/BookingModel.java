package com.model;

public class BookingModel {

    // Booking details
    private int bookingId;
    private String themeName;
    private String eventType;
    private String bookingDate;
    private String bookingStatus;
    private String description;

    // Service and payment details
    private String services;

    // User and venue relation details
    private int createdBy;
    private int venueId;
    private String venueName;


    // Booking getters and setters

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public String getThemeName() { return themeName; }
    public void setThemeName(String themeName) { this.themeName = themeName; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }


    // Service and payment getters and setters

    public String getServices() { return services; }
    public void setServices(String services) { this.services = services; }

    // User and venue relation getters and setters

    public int getCreatedBy() { return createdBy; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }

    public int getVenueId() { return venueId; }
    public void setVenueId(int venueId) { this.venueId = venueId; }

    public String getVenueName() { return venueName; }
    public void setVenueName(String venueName) { this.venueName = venueName; }
}