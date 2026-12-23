package pec.sem_5.day22;

public class Program4 {
	
	void m1() throws ArithmeticException{
		System.out.println(10/0);
	}
	
	void m2() throws ArithmeticException{
		System.out.println("M2 start executing");
		m1();
		System.out.println("M2 ends");
	}
	
	public static void main(String[] args) {
		Program4 p=new Program4();
		try {
			p.m2();
		}
		catch(ArithmeticException e) {
			System.out.println("Divide by 0");
		}
	}
}