package Polymorphism;

//method Overloading
public class Instagram {
	void login() {
		System.out.println("Already logged in");
		
	}
	
	void login(String userid) {
		System.out.println("Loging in using  username");
		}
	
	void login(String mobileno,int pwd) {
		System.out.println("Loging in using  MobileNumber and Password");
		}
	
	void login(String email,String pwd) {
		System.out.println("Loging in using  email and password");
		
	}

	public static void main(String[] args) {
		Instagram i=new Instagram();
		i.login();
		i.login("wanted_ram_");
		i.login("9345867687",1234);
		i.login("siva@gmail.com", "siva123");
	}

}
