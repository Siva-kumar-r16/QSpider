package pec.sem_5.day9;

public class Son extends Father {
	
	String name="Aman";
	
	void display() {
		System.out.println("Father name is "+ super.name);
		System.out.println("Son name is "+ this.name);
	}
	public static void main(String[] args) {
		Son s =new Son();
		s.display();
	}

}
