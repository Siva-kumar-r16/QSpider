package pec.sem_5.day10;
import java.util.Scanner;

public class BuzzNumber {
	
	static boolean isBuzzNumber(int n) {
		
		if(n%7==0 || n%10==7)
			return true;
		return false;
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number to find Buzz Number : ");
		int n=sc.nextInt();
		
		if(isBuzzNumber(n)) {
			System.out.println(n+ " is Buzz Numebr");
			
		}
		else {
			System.out.println(n+" is not Buzz Number");
		}
	}

}
