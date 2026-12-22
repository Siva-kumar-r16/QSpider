package pec.sem_5.day21;

public class Demo1 {
	
	public static void main(String[] args) {
		int a=10;
		int b=0;
		System.out.println("Program start");
		
		try {
			System.out.println("bye");
			System.out.println(a/b);
			System.out.println("hi");
		}
		
		catch(Exception e) {
			System.out.println("Please do not devide by zero");
		}
		
		System.out.println("Program ends");
	}

}
