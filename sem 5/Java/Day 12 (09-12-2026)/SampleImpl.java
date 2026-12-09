package pec.sem_5.day12;

public class SampleImpl implements Sample {
	
	public void test() {
		System.out.println("Testing");
	}
	
	public static void main(String[] args) {
		SampleImpl s= new SampleImpl();
		s.test();
	}

}
