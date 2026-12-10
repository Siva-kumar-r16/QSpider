package pec.sem_5.day8.inheritence;

public class Child extends Parent {
	
	void display() {
		System.out.println(a);
		System.out.println(b);
		test();
		sample();
	}
	
	public static void main(String[] args) {
		System.out.println(a);
		Child c=new Child();
		System.out.println(c.b);
		c.sample();  
		test();
	}

}