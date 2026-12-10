package pec.sem_5.day10;

public class MainClass3 {
	
	public static void main(String[] args) {
		Person p= new Study();
		Study s = (Study) p;
		
		s.name();
		s.grade();
	}
}