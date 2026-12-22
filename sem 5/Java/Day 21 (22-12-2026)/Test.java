package pec.sem_5.day21;

public class Test {
	public static void main(String[] args) {
		String s="abc";
		System.out.println(s.length());
		System.out.println();
		try {
			System.out.println(s.charAt(3)); //StringIndexOutOfBoundsException
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println("Index out of range");
		}
		finally {
			System.out.println("Programe Completed");
		}
	}
}
