package com.model;

public class ActivityModel {

    // Booking details
    private int bookingId;
    private String themeName;
    private String eventType;
    private String bookingDate;
    private String bookingStatus;
    private String bookingDescription;

    // Venue details
    private int venueId;
    private String venueName;
    private String venueLocation;
    private String venueImage;

    // Expense details
    private int expenseId;
    private String expenseCategory;
    private double expenseAmount;

    // Payment details
    private int paymentId;
    private double amountPaid;
    private String paymentDate;
    private String paymentMethod;
    private String paymentStatus;

    // Whether user can cancel booking
    private boolean canCancel;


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

    public String getBookingDescription() { return bookingDescription; }
    public void setBookingDescription(String bookingDescription) { this.bookingDescription = bookingDescription; }


    // Venue getters and setters

    public int getVenueId() { return venueId; }
    public void setVenueId(int venueId) { this.venueId = venueId; }

    public String getVenueName() { return venueName; }
    public void setVenueName(String venueName) { this.venueName = venueName; }

    public String getVenueLocation() { return venueLocation; }
    public void setVenueLocation(String venueLocation) { this.venueLocation = venueLocation; }

    public String getVenueImage() { return venueImage; }
    public void setVenueImage(String venueImage) { this.venueImage = venueImage; }


    // Expense getters and setters

    public int getExpenseId() { return expenseId; }
    public void setExpenseId(int expenseId) { this.expenseId = expenseId; }

    public String getExpenseCategory() { return expenseCategory; }
    public void setExpenseCategory(String expenseCategory) { this.expenseCategory = expenseCategory; }

    public double getExpenseAmount() { return expenseAmount; }
    public void setExpenseAmount(double expenseAmount) { this.expenseAmount = expenseAmount; }


    // Payment getters and setters

    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }

    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }

    public String getPaymentDate() { return paymentDate; }
    public void setPaymentDate(String paymentDate) { this.paymentDate = paymentDate; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }


    // Cancel permission getter and setter

    public boolean isCanCancel() {return canCancel;}
    public void setCanCancel(boolean canCancel) {this.canCancel = canCancel;}
}