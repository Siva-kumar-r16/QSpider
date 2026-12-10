package pec.sem_5.day10;

public class MainClass4 {
	
	public static void main(String[] args) {
		Vehicle v=new Bike();
		Bike b=(Bike) v;
		b.type();
		b.pickUp();
	}

}
