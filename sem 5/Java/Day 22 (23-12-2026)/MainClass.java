package pec.sem_5.day22;

public class MainClass {
	
	static InvalidPINException e = new InvalidPINException();
	
	public static void main(String[] args) {
		String pin="123";
		try {
			e.invalidPin(pin);
		} catch (Exception e) {
			System.out.println("Invalid");
		}
	}

}
