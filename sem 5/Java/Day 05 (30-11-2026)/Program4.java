package pec.sem_5.day5;

public class Program4 {
	
	String name;
	int id;
	
	Program4(String name,int id){
		this.name=name;
		this.id=id;
	}
	
	public static void main(String[] args) {
		
		Program4 p1=new Program4("Nitesh",101);
		System.out.println(p1.name);
		
		Program4 p2=new Program4("Ram",102);
		System.out.println(p2.name);
	}

}
