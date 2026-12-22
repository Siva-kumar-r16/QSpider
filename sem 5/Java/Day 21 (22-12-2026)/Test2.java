package pec.sem_5.day21;

public class Test2 {
	public static void main(String[] args) {
		int arr[]= {1,2,3};
		System.out.println(arr.length);
		try {
			System.out.println(arr[6]);//ArrayIndexOutOfBoundsException
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array out of range");
		}
		finally {
			System.out.println("thala finsihes of in style");
		}
	}
	

}
