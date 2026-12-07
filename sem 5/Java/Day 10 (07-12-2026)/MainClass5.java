package pec.sem_5.day10;

public class MainClass5 {
	
	public static void main(String[] args) {
		Employee e =new Tester();
		if(e instanceof Developer) {
			Developer d = (Developer) e;
			System.out.println(d.name);
			System.out.println(d.code);
		}
		
		else {
			System.out.println("Developer object is not there");
		}
		
		if(e instanceof Tester) {
			Tester t =(Tester) e;
			System.out.println(t.name);
			System.out.println(t.test);
		}
		
		else {
			System.out.println("tester object is not there");
		}
	}

}
