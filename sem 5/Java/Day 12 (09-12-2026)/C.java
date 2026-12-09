package pec.sem_5.day12;

public class C implements A,B {

	@Override
	public void play() {
		System.out.println("H");
	}
	
	@Override
	public void stop() {
		System.out.println("I");
	}
	
	public static void main(String[] args) {
		C c1=new C();
		c1.play();
		c1.stop();
	}
}
