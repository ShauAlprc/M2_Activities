package com.bpi.Act3;

public class Car {
    private String brand;
    private String model;
    private int year;
    private int currentOdometer;
    private int odometerAtLastService;

    // PMS settings (defaults)
    private int serviceIntervalKm = 5000;  

    //no-args constructor
    public Car() {
    }
    
    //parametrized constructor
    public Car(String brand, String model, int year,
               int currentOdometer, int odometerAtLastService) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.currentOdometer = currentOdometer;
        this.odometerAtLastService = odometerAtLastService;
    }

    /** getters and setters **/
    public String getBrand() {
        return this.brand;
    }

    void setBrand(String brand) {
    	this.brand = brand;
    }
    
    public String getModel() {
    	return this.model;
    }

	void setModel(String model) {
    	this.model = model;
    }
    
	public int getYear() {
		return this.year;
	}
	
    void setYear(int year) {
    	this.year = year;
    }
    
    public void setServiceIntervalKm(int serviceIntervalKm) { 
    	this.serviceIntervalKm = serviceIntervalKm; }
    /** getters and setters **/
    
    
    //Method to check if car needs maintenance
    public String checkMaintenance(Car car) {
        int kmSinceService = currentOdometer - odometerAtLastService;
        
        String reason = null;
        
        if (kmSinceService == 0) {
        	reason = "No odometer info " + "for " + model + ".";
        } else if (kmSinceService >= serviceIntervalKm) {
            reason = "PMS needed " + "for " + model + "- " + kmSinceService + " km since last service." ;
        } else {
        	reason = "PMS not yet due " + "for " + model + "- " + kmSinceService + " km since last service." ;
        }
        return reason;
    }

    //Method to display car details
    public void show(Car car) {
    	System.out.println("This car is " + model + " from "+ brand + ", purchased last " + year + ".");
    }
    
}

