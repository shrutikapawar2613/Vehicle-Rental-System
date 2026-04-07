package com.linkcode.vehicleRentalSystem;

public class Vehicle {

	private String vehicleId;
	private double rentalRate;
	private boolean isAvailable;
	private int rentedDays;
	private boolean underMaintanance;
	
	Vehicle(String id,double rate){
		this.vehicleId=id;
		this.rentalRate=rate;
		this.isAvailable=true;
		this.underMaintanance=false;
		this.rentedDays=0;
	}
	public boolean rent(Customer cust,int no) {
		if(this.isAvailable) {
			double amount=rentalRate*no;
			System.out.println("Amount to Pay"+amount);
			if(PaymentGetway.processPayment(amount)) {
				this.isAvailable=false;
				this.rentedDays=no;
				String msg= EmailService.sendBookingConfirmation(cust,this,amount);
				ReciptGenerator.generateRecipt(msg);
				
				return true;
			}
		}
		return false;
		
	}
	public void returnvehicle() {
		this.isAvailable=true;
		this.rentedDays=0;
	}
	public void sendForMaintanance() {
		if(this.isAvailable) {
			this.underMaintanance=true;
			this.isAvailable=false;
		}else {
			System.out.println("No");
		}
	}
	public void completemaintenance() {
		if(this.underMaintanance) {
			this.underMaintanance=false;
			this.isAvailable=true;
		}else {
			System.out.println("Yes");
		}
	}
	
	
	public String getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(String vehicleId) {
		this.vehicleId = vehicleId;
	}
	public double getRentalRate() {
		return rentalRate;
	}
	public void setRentalRate(double rentalRate) {
		this.rentalRate = rentalRate;
	}
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public int getRentedDays() {
		return rentedDays;
	}
	public void setRentedDays(int rentedDays) {
		this.rentedDays = rentedDays;
	}
	public boolean isUnderMaintanance() {
		return underMaintanance;
	}
	public void setUnderMaintanance(boolean underMaintanance) {
		this.underMaintanance = underMaintanance;
	}
}
