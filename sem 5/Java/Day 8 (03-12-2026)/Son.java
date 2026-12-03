package pec.sem_5.day8.inheritence;

public class Son extends Father{
	
	int house;
	int bike;
	
	public static void main(String[] args) {
		Son s = new Son();
		System.out.println(s.car);
		System.out.println(s.house);
		System.out.println(s.bike);
		
		Father f = new Father();
		System.out.println(f.car);
		//System.out.println(f.house); Parent cant access child
		System.out.println(f.aura);

	}

}
