package pec.sem_5.day10;

public class MainClass {

	public static void main(String[] args) {
		
		Car  c=new Car();
		Vehicle v=c;
		v.type();
		//v.start()
		c.start();
		c.type();  
		
		Bike b=(Bike) v;
		System.out.println(b.color);
	}
}
