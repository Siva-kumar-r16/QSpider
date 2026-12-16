package pec.sem_5.day15;

import java.util.Objects;

public class Munch {

	int price;
	int quantity;
	
	public Munch(int price,int quantity) {
		this.price=price;
		this.quantity=quantity;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(price,quantity);
	}
	
	public static void main(String[] args) {
		Munch m1=new Munch(5,3);
		Munch m2=new Munch(5,3);
		
		System.out.println(m1.hashCode());
		System.out.println(m2.hashCode());
	}
}
