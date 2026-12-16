package pec.sem_5.day16;

import java.util.Arrays;

public class Example {
	
	public static void main(String[] args) {
		String s1="HELLO";
		String s2="panimalar";
		String s3="Qspider Jspider Pyspider Prospider";
		String s4="panimalar";
		String s5="	 panimalar ";
		String s6="";
		String s7=" ";

		System.out.println(s1.charAt(3));//L
		System.out.println(s1.indexOf("L"));//2
		System.out.println(s1.indexOf('L',3));
		System.out.println(s1.lastIndexOf("L"));
		System.out.println(s2.substring(1,7));
		
		String arr[]=s3.split(" ");
		
		for(String i: arr) {
			System.out.println(i);
		}
		
		System.out.println(s2.equalsIgnoreCase(s4));
		
		System.out.println(s2.startsWith("p"));
		System.out.println(s2.endsWith("lar"));
		
		System.out.println(s5.strip());
		System.out.println(s5.stripLeading());
		System.out.println(s5.stripTrailing());
		
		char arr1[] =s2.toCharArray();
		System.out.println(Arrays.toString(arr1));
		System.out.println(s2.length());
		System.out.println(s2.isEmpty());
		System.out.println(s6.isEmpty());
		System.out.println(s7.isEmpty());

		
		System.out.println(s6.isBlank());
		System.out.println(s7.isBlank());
	}
}