package pec.sem_5.day22;

import java.util.Scanner;

public class Program3 {
	public static void main(String[] args) {
		try(Scanner sc=new Scanner(System.in)){
			System.out.println("Enter a number ");
			int n=sc.nextInt();
			System.out.println(n);
		}
		catch(Exception e) {
			System.out.println("input mismatch");
		}
	}
}