package com.linkcode.vehicleRentalSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainServices {
	static Scanner sc=new Scanner(System.in);
	static VehicleInventory inventory=new VehicleInventory();
	static boolean flag=true;
	

	public static void main(String[] args) {
		intialzeVehicle();
		boolean flag=true;
		while(flag) {
		System.out.println("----------Vehicle Rental System-------------");
		System.out.println("1.Admin");
		System.out.println("2.Customer");
		System.out.println("Enter your choice");
		int ch=sc.nextInt();
		switch(ch) {
		case 1-> showAdminMenu();
		case 2-> showCustomerMenu();
		case 3->flag=false;
		default->System.out.println("Invalid choice");
		}
	}
	}

	private static void intialzeVehicle() {
		inventory.addVehicle(new Car("c001",5000,7));
		inventory.addVehicle(new Car("c002",4000,7));
		inventory.addVehicle(new Bike("b001",5000,true));
		inventory.addVehicle(new Bike("b002",5000,false));
		inventory.addVehicle(new Bus("bs001",5000,7));
		inventory.addVehicle(new Bus("bs002",5000,7));
		
	}

	private static void showCustomerMenu() {
		boolean f=true;
		System.out.println("------------Form-----------------");
		System.out.println("Enter your name:");
		String name=sc.next();
		sc.nextLine();
		System.out.println("Enter your email:");
		String email=sc.nextLine();
		System.out.println("Enter your mobile:");
		long mobile=sc.nextLong();
		System.out.println("Licescence Available:(yes/No)");
		String la=sc.next();
		boolean ls=la.equalsIgnoreCase("yes");
		
		Customer customer=new Customer(name, mobile, email, ls);
		while(f) {
			System.out.println("1.Show Available cars");
			System.out.println("2.Show Available Bike");
			System.out.println("3.Show Available Bus");
			System.out.println("4.Rent a Vehicle");
			System.out.println("5.Return Rented Vehicles");
			System.out.println("6.View Rented Vehicles");
			System.out.println("7.Exit");
			System.out.println("Enter your choice:");
			int ch=sc.nextInt();
			switch(ch) {
			case 1-> inventory.showAvailableVehicles(Car.class);
			case 2-> inventory.showAvailableVehicles(Bike.class);
			case 3-> inventory.showAvailableVehicles(Bus.class);
			case 4->{
				System.out.println("Enter Vehicle Id:");
				String id=sc.next();
				System.out.println("enter no of days:");
				int no=sc.nextInt();
				Vehicle vehicle=FindVehicleById(id);
				customer.rentVehicles(vehicle,no);
			}
			case 5->{
				System.out.println("Enter vehicle Id:");
				String id=sc.next();
				Vehicle vehicle= FindVehicleById(id);
				if(vehicle!=null) {
					customer.returnvehicles(vehicle);
					
				}
				System.out.println("return vehicle succesfully!");
			}
			case 6->{
				customer.viewRentedVehicles();
			}
			case 7->f=false;
			default->System.out.println("Invalid choice");
			}
		}
		
	}

	private static Vehicle FindVehicleById(Vehicle vehicle, int no) {
		
		return null;
	}

	private static void showAdminMenu() {
		
		System.out.println("Enter Username:");
		String username=sc.next();
		System.out.println("Enter Password:");
		String pass=sc.next();
		
		if(Admin.authenticate(username,pass)) {
			boolean adminFlag = true;

	        while(adminFlag) {
			System.out.println("---------------------------menu----------------------------");
			System.out.println("1.Add");
			System.out.println("2.remove vehicle");
			System.out.println("3.send vehicle for maintanance");
			System.out.println("4.complete vehicle maintanance");
			System.out.println("5.show all vehicle info");
			System.out.println("6.Exit");
			System.out.println("Enter your choice:");
			int ch=sc.nextInt();
			switch(ch) {
			case 1->{
				System.out.println("1.Car");
				System.out.println("2.Bus");
				System.out.println("3.Bike");
				System.out.println("Enter choice:");
				int choice=sc.nextInt();
				System.out.println("Enter vehicle Id:");
				String id=sc.next();
				System.out.println("Enter rental rate:");
				double rate=sc.nextDouble();
				switch(choice) {
				case 1->{
					System.out.println("Enter no of seats");
					int no=sc.nextInt();
					Car car= new Car(id,rate,no);
					inventory.addVehicle(car);
					System.out.println("Car added succesfully");
				}
				case 2->{
					System.out.println("Enter no of seats");
					int no=sc.nextInt();
					Bus bus= new Bus(id,rate,no);
					inventory.addVehicle(bus);
					System.out.println("Bus added succesfully");
				}
				case 3->{
					System.out.println("Helmet Available? (yes/no):");
					String ha=sc.next();
					boolean hat=ha.equalsIgnoreCase("yes");
					inventory.addVehicle(new Bike(id,rate,hat));
					System.out.println("bike added succesfully");
				}
				default->System.out.println("invalid choice:");
				}
			}
			case 2->{
				System.out.println("Enter Vehicle Id");
				String id=sc.next();
				Vehicle vehicle=FindVehicleById(id);
				if(vehicle!=null) {
					System.out.println("Vehicle Found");
					inventory.removeVehicle(vehicle);
				}else {
					System.out.println("vehicle Not Found");
				}			
			}
		     case 3->{
		    	 System.out.println("Enter Vehicle id");
		    	 String id=sc.next();
		    	 Vehicle vehicle=FindVehicleById(id);
		    	 vehicle.sendForMaintanance();
		    	 System.out.println("Vehicle Marked for maintanance");
		     }
			case 4->{
				 System.out.println("Enter Vehicle id");
		    	 String id=sc.next();
		    	 Vehicle vehicle=FindVehicleById(id);
		    	 if(vehicle!=null) {
		    		 vehicle.completemaintenance();
		    		 System.out.println("Maintanance completed successfully");
		    	 }else {
		    		 System.out.println("vehicle not found");
		    	 }
			}
			case 5->{
				System.out.println("---All Vehicles---");
				ArrayList<Vehicle> vehicles=inventory.getAllVehicles();
				System.out.println("-----------------Vehicle list------------------");
				System.out.println("-------------------------------------------------------");
				System.out.println("|    vehicle Id    |    Rental Rate    |    Available     |");
				System.out.println("--------------------------------------------------------");
				for(Vehicle veh:vehicles) {
					System.out.println("|\t\t"+veh.getVehicleId()+"|\t\t"+veh.getRentalRate()+"|\t\t"+(veh.isAvailable()?"yes":"No")+"\t|");
				}
			}
			case 6-> flag=false;
			}
	        }
		}else {
			System.out.println("Invalid username or password");
		}
	}

	private static Vehicle FindVehicleById(String id) {
		List<Vehicle> vehicles=inventory.getAllVehicles();
		for(Vehicle veh:vehicles) {
			if(veh.getVehicleId().equals(id)) {
				return veh;
			}
		}

		return null;
	}
}

