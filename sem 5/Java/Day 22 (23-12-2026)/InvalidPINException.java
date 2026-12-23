package pec.sem_5.day22;

public class InvalidPINException extends Exception {
	
	public InvalidPINException() {
		
	}
	
	public InvalidPINException(String msg) {
		super(msg);
	}
	
	void invalidPin(String s) throws InvalidPINException{
		if(s==null|| s.length()<6) {
			InvalidPINException e =new InvalidPINException("Valid pin");
			throw e;
		}
	}

}
