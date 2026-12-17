package pec.sem_5.day18;

public class InorderReverse {
	
	public static void main(String[] args) {
		String s="Java is fun",rev="";
		String arr[] = s.split(" ");
		
		for (int i=arr.length-1;i>=0;i--) {
			rev=rev+arr[i]+" ";
		}
		
		System.out.println(rev);
	}

}
