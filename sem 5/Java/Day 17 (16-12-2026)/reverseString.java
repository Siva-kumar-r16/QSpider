package pec.sem_5.day17;

public class reverseString {
	
	public static void main(String[] args) {
		String s=(String) "Hello";
		String ns= "";
		
		for (int i=s.length()-1;i>=0;i--) {
			ns=ns+s.charAt(i);
		}	
		System.out.println(ns);
	}
}