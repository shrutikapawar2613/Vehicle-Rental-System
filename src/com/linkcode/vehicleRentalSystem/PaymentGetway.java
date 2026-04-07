package com.linkcode.vehicleRentalSystem;

import java.util.Scanner;

public class PaymentGetway {
	static Scanner sc=new Scanner(System.in);

	public static boolean processPayment(double amount) {
		
		System.out.println("Enter amount to pay:");
		double am=sc.nextDouble();
		if(am>=amount) {
			System.out.println("Transaction Complete:"+am);
			return true;
		}else {
			System.out.println("Incomplete payment:");
			System.out.println("Please pay Remaining Amount:"+(amount-am));
			return false;
		}
		
	}

}
