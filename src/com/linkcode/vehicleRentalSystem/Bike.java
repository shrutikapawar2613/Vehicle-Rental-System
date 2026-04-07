package com.linkcode.vehicleRentalSystem;

public class Bike extends Vehicle{
	private boolean helmateAvailable;

	Bike(String id, double rate,boolean ha) {
		super(id, rate);
		this.helmateAvailable=ha;
	}
public void displayInfo() {
		
	}

}
