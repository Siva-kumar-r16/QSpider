package pec.sem_5.day22;

public class Program1 {
	public static void main(String[] args) {
		String s="abs";
		try {
			System.out.println(s.charAt(2));
			System.out.println(10/0);
		}
		catch(ArithmeticException e) {
			System.out.println("Divide by zero");
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println("Out of bound");
		}
	}

}
