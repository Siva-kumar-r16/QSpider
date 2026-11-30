package pec.sem_5.day5;

public class Program2 {
	
	int id;
	double price;
	
	public Program2() {
		id=101;
		price=200;
		
	}
	
	public static void main(String[] args) {

		Program2 p1=new Program2();
		Program2 p2=new Program2();
		
		System.out.println(p1.id);
		System.out.println(p2.id);
		
	}

}
