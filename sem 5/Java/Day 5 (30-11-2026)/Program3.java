package pec.sem_5.day5;

public class Program3 {
	
	String name;
	int id;
	
	Program3(String n,int i){
		name=n;
		id=i;
	}
	
	public static void main(String[] args) {
		
		Program3 p1=new Program3("Nitesh",101);
		System.out.println(p1.name);
		
		Program3 p2=new Program3("Ram",102);
		System.out.println(p2.name);
	}

}
