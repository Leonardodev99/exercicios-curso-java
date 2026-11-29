package exercomposition.application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import exercomposition.entities.Client;
import exercomposition.entities.Order;
import exercomposition.entities.OrderItem;
import exercomposition.entities.Product;
import exercomposition.entities.enums.OrderStatus;

public class Program {

    public static void main(String[] args) throws ParseException {
        
        SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter client data:");
        System.out.print("Name: ");
        String nameClient = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Birth date (DD/MM/YYYY): ");
        Date birthDate = sdf1.parse(sc.next());
        sc.nextLine();
        System.out.println("Enter order data:");
        System.out.print("Status: ");
        String status = sc.nextLine();

        Order order = new Order(new Date(), OrderStatus.valueOf(status), new Client(nameClient, email, birthDate));

        System.out.print("How many items to tihs order? ");
        int n = sc.nextInt();
        
        for(int i = 1; i <= n ; i++) {
            System.out.println("Enter #" + i + " item data:");
            sc.nextLine();
            System.out.print("Product name: ");
            String productName = sc.nextLine();
            System.out.print("Product price: ");
            double price = sc.nextDouble();
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();

            order.addOrder(new OrderItem(quantity, new Product(productName, price)));
        }

        System.out.println();
        System.out.println(order);

        sc.close();
    }

}
