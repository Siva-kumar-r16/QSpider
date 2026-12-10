package pec.sem_5.day13;

import java.util.Scanner;

public class MainClass2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter amount: ");
		double amount = sc.nextDouble();

		System.out.println("1. Festival Discount");
		System.out.println("2. Membership Discount");
		System.out.println("3. Regular Customer");
		System.out.print("Enter choice: ");
		int choice = sc.nextInt();

		DiscountCalculator d = null;

		switch (choice) {
		case 1:
			d = new FestivalDiscount();
			break;
		case 2:
			d = new MemebrshipDiscount();
			break;
		case 3:
			d = new RegularCustomer();
			break;
		default:
			System.out.println("Invalid choice");
			sc.close();
			return;
		}

		double discount = d.calculateDiscount(amount);
		System.out.println("Discount: " + discount);
		System.out.println("Final Amount: " + (amount - discount));

		sc.close();
	}
}