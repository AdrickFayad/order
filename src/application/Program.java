package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Program {

	public static void main(String[] args) throws ParseException {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); 
		OrderItem orderItem = new OrderItem();
		
		System.out.println("Enter cliente data:");
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Birth Date (HH/MM/YYYY): ");
		Date birthDate = sdf.parse(email);
		Client client = new Client(name, email, birthDate);
		
		System.out.println("Enter other data:");
		System.out.print("Status: ");
		String status = sc.nextLine();
		Order order = new Order(OrderStatus.valueOf(status));
		System.out.print("How many items to this order? ");
		int n = sc.nextInt();
		for (int i=0; i<n; i++) {
			System.out.println(" Enter #" + (i+1) +" item data:");
			System.out.print("Product name: ");
			String productName = sc.nextLine();
			System.out.print("Product price: ");
			Double productPrice = sc.nextDouble();
			System.out.print("Quantity: ");
			Integer quantity = sc.nextInt();
			orderItem = new OrderItem(quantity, productPrice);
			Product product = new Product(productName, productPrice);
						
		}
		
		System.out.println("\nORDER SUMMARY: ");
		System.out.println("Order moment: " + order.getMoment());
		System.out.println("Order status: " + order.getStatus());
		System.out.println(client);
		System.out.println("Order items:");
		System.out.println(orderItem);
		System.out.printf("Total Price: $%.2f%n", order.total());
		
				
		sc.close();
	}

}
