package pec.sem_5.day22;
import java.util.Scanner;

public class Program2 {
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		try {
			int n=sc.nextInt();
			System.out.println(n);
		}
		
		catch(Exception e) {
			System.out.println("Input mismatch");
		}
		
		finally {
			sc.close();
		}
	}

}
