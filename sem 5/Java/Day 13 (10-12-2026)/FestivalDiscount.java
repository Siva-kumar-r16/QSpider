package pec.sem_5.day13;

public class FestivalDiscount implements DiscountCalculator {

	public double calculateDiscount(double amount) {
		if(amount>2000.00)
			return amount * 0.20;
		else
			return amount * 0.10;
	}
}