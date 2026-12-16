package pec.sem_5.day17;

public class PrintFirstAndLastWord {
	
	public static void main(String[] args) {
		String s="  Java is easy to learn  ";
		
		s=s.strip();
		String arr[]=s.split(" ");
		
		System.out.println(arr[0]);
		System.out.println(arr[arr.length-1]);
	}
}