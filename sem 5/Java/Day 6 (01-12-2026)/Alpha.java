package pec.sem_5.day6;

public class Alpha {//Program3
	
	int a;
	static int  b;
	{
		System.out.println("Non-static IB");
	}
	
	static {
		System.out.println("Static I-B");
	}
	
	public Alpha(int a) {
		this.a=a;
		System.out.println("Conatructor is extractong");
	}
	
	public static void main(String[] args) {
		System.out.println("main method");
		Alpha a=new Alpha(10);
	}

}
