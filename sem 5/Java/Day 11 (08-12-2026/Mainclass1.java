package Polymorphism;

public class Mainclass1 {

	public static void main(String[] args) {
		Vehicle v=new Vehicle();
		v.start();
		
		Bike b=new Bike();
		b.start();
		
		Car c=new Car();
		c.start();
	}

}
