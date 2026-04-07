package com.linkcode.vehicleRentalSystem;

import java.util.ArrayList;

public class VehicleInventory {

    ArrayList<Vehicle> vehicles;

    public VehicleInventory() {
        this.vehicles = new ArrayList();
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
    	vehicles.remove(vehicle);
    	System.out.println("Vehicle Remove Successfully");
    }

    public ArrayList getAllVehicles() {
       return vehicles;
    	
    }

    public void showAvailableVehicles(Class<?> type) {
    	System.out.println("----------"+type.getSimpleName()+"List---------");
 
    		
    		System.out.println("-----------------Vehicle list------------------");
			System.out.println("-------------------------------------------------------");
			System.out.println("|    vehicle Id    |    Rental Rate    |    Available     |");
			System.out.println("--------------------------------------------------------");
			for(Vehicle veh:vehicles) {
				if(type.isInstance(veh)&&veh.isAvailable()) {
					
					 System.out.println("|\t\t"+veh.getVehicleId()+"|\t\t"+veh.getRentalRate()+"|\t\t"+(veh.isAvailable()?"yes":"No")+"\t|");
				}
    	}
			
    }
   
}