package Polymorphism;

//Method overloading to achieve compile time polymorphism
public class Flipkart {
	void payment() {
		System.out.println("COD");
	}
	
	void payment(String upi) {
		System.out.println("UPI payment");
	}

	void payment(String id,String pwd) {
		System.out.println("Net Banking");
	}

	void payment(long no) {
		System.out.println("Card payment");
	}
	
	
	public static void main(String[] args) {
		Flipkart f=new Flipkart();
		f.payment();
		f.payment("F7890");
		f.payment("G76899","1234");
		f.payment(1234);
	}

}
