package pec.sem_5.day13;

public class RegularCustomer implements DiscountCalculator {

	public double calculateDiscount(double amount) {
		
		if (amount>5000.00)
			return amount * 0.5;
		else
			return amount*0;
	}
}