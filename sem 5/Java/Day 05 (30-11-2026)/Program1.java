package pec.sem_5.day5;

public class Program1 {
	
	int id;
	double price;
	
	public static void main(String[] args) {

		Program1 p1 = new Program1();
		p1.id=101;
		p1.price=100.0;
				
		Program1 p2= new Program1();
		p2.id=102;
		p2.price=100;
		
		System.out.println(p1.id);
		System.out.println(p2.id);
		
	}

}
