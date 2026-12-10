package pec.sem_5.day13;

public class MemebrshipDiscount implements DiscountCalculator {

	public double calculateDiscount(double amount) {
		return amount * 0.15;
	}
}