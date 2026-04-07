package com.linkcode.vehicleRentalSystem;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import java.time.LocalDate;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import javax.mail.Transport;

public class EmailService {
	
	private final static String sendermail="shrutikapawar2613@gmail.com";
	public final static String senderpass="bjit ahhp tawp fzoh";

	public static String sendBookingConfirmation(Customer cust, Vehicle vehicle, double amount) {
		String title="Vehicle rental Confirmation";
		String body="Respected"+cust.getName()+",\n"+
					"Vehicle Id:"+vehicle.getVehicleId()+"\n"
					+"Rental Rate:"+vehicle.getRentalRate()+"\n"
					+"Total Bill:"+amount+"\n"
					+"Paid Amount:"+amount+"\n"
					+"No of days:"+vehicle.getRentedDays()+"\n"
					+"Day start from:"+LocalDate.now()+"\n"
					+"End Date:"+LocalDate.now().plusDays(vehicle.getRentedDays())+"\n";
		
		//set properties 
		
		Properties properties =new Properties();
		 properties.put("mail.smtp.auth", "true");
		 properties.put("mail.smtp.starttls.enable", "true");
		 properties.put("mail.smtp.host", "smtp.gmail.com");
		 properties.put("mail.smtp.port", "587");
		
		// intialize inbuilt mail sender classes 

		 Session session=Session.getInstance(properties,new Authenticator() {
		 @Override

		 protected PasswordAuthentication getPasswordAuthentication() {
		 return new PasswordAuthentication(sendermail, senderpass);
		 }


		 });
		 
		// actual mail send 
		 Message message =new MimeMessage(session);
		 try {
		 message.setFrom(new InternetAddress(sendermail));
		 message.setRecipient(Message.RecipientType.TO, new InternetAddress(cust.getEmail()));
		 message.setSubject(title);
		 message.setText(body);
		 
		//Send the Mail


		 Transport.send(message);
		 System.out.println("Email send to"+cust.getEmail());
		 } catch (AddressException e) {
		 // TODO Auto-generated catch block
		 e.printStackTrace();
		 } catch (MessagingException e) {
		 // TODO Auto-generated catch block
		 e.printStackTrace();
		 }
		 
		return body;
	}

}
