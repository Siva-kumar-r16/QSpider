package pec.sem_5.day15;

public class Bottle {
	
	int qt;
	double price;
	
	Bottle(int qt,double price){
		this.qt=qt;
		this.price=price;
	}
	
	public static void main(String[] args) {
		Bottle b1=new Bottle(2, 200.00);
		Bottle b2=new Bottle(2, 200.00);
		
		System.out.println(b1);
		System.out.println(b2);
		System.out.println(b1.equals(b2));
		System.out.println(b1==b2);


	}

}
