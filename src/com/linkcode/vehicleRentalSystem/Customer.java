package com.linkcode.vehicleRentalSystem;

import java.util.ArrayList;

public class Customer {
	private String name;
	private long mobile;
	private String email;
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	private boolean isLicescneceAvailable;
	
	private ArrayList<Vehicle> rentedVehicles;
	
	public Customer(String name,long mobile,String email,boolean la) {
		this.name=name;
		this.mobile=mobile;
		this.email=email;
		this.isLicescneceAvailable=la;
		this.rentedVehicles=new ArrayList();
	}
	public void rentVehicles(Vehicle veh,int no) {
		if(veh.isAvailable()) {
			if(veh.rent(this,no)) {
				System.out.println("Process Completed!");
				this.rentedVehicles.add(veh);
			}else {
				System.out.println("process Incomplete!");
			}
		}else {
			System.out.println("Vehicle not present");
		}
	}
	public void returnvehicles(Vehicle vehicle) {
		if(!vehicle.isAvailable()) {
			vehicle.returnvehicle();
			rentedVehicles.remove(vehicle);
		}
		
	}
	public long getMobile() {
		return mobile;
	}
	public void setMobile(long mobile) {
		this.mobile = mobile;
	}
	public boolean isLicescneceAvailable() {
		return isLicescneceAvailable;
	}
	public void setLicescneceAvailable(boolean isLicescneceAvailable) {
		this.isLicescneceAvailable = isLicescneceAvailable;
	}
	public ArrayList getRentedVehicles() {
		return rentedVehicles;
	}
	public void setRentedVehicles(ArrayList rentedVehicles) {
		this.rentedVehicles = rentedVehicles;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void viewRentedVehicles() {
		System.out.println("\tCustomer Name \t:\t"+this.name);	
		System.out.println("-----------------Rented Vehicle list------------------");
		System.out.println("-----------------------------------------------------------------------------");
		System.out.println("|    vehicle Id    |    Rental Rate    |    Available     |  Rented Days   |");
		System.out.println("------------------------------------------------------------------------------");
		for(Vehicle veh:rentedVehicles) {
			
				 System.out.println("|\t\t"+veh.getVehicleId()+"|\t\t"+veh.getRentalRate()+"|\t\t"+(veh.isAvailable()?"yes":"No")+"\t|"+veh.getRentedDays());
	
		    }
			System.out.println("------------------------------------");

			
	    }
	public String getName() {
		
		return name;
	}
	
}
