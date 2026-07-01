package com.model;
//
public class ServiceModel {

    // Service details
    private int serviceId;
    private String serviceName;
    private double price;


    // Service getters and setters

    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) { this.serviceId = serviceId; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}