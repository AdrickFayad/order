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
		
		System.out.println("Enter cliente data:");
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Birth Date (HH/MM/YYYY): ");
		Date birthDate = sdf.parse(sc.nextLine());
		Client client = new Client(name, email, birthDate);
		
		System.out.println("Enter order data:");
		System.out.print("Status: ");
		String status = sc.nextLine();
		
		Order order = new Order(OrderStatus.valueOf(status), client);
		System.out.print("How many items to this order? ");
		int n = sc.nextInt();
sc.nextLine();
			
		for (int i=1; i<=n; i++) {
			System.out.println(" Enter #" + i +" item data:");
			System.out.print("Product name: ");
String productName = sc.nextLine();
			System.out.print("Product price: ");
Double productPrice = sc.nextDouble();
				sc.nextLine();
sc.nextLine();
				System.out.print("Quantity: ");
			Integer quantity = sc.nextInt();
				sc.nextLine();			
			Product product = new Product(productName, productPrice);
			OrderItem orderItem = new OrderItem(quantity, productPrice, product);
			order.addItem(orderItem);			
		}
		
		System.out.println("\nORDER SUMMARY: ");
		System.out.println("Order moment: " + order.getMoment());
		System.out.println("Order status: " + order.getStatus());
		System.out.println(client);
		System.out.println("Order items:");
		for (OrderItem item : order.getItems()) {
			System.out.println(item);
		}		System.out.printf("Total Price: $%.2f%n", order.total());
		
				
		sc.close();
	}

}
