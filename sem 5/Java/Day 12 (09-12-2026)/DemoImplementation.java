package pec.sem_5.day12;

public class DemoImplementation extends Demo{
	
	@Override
	void test() {
		System.out.println("Tesy is executing");
	}
	
	@Override
	void run() {
		System.out.println("run running in implementation");
	}
	public static void main(String[] args) {
		DemoImplementation d =new DemoImplementation();
		d.test();
		d.run();
	}
}