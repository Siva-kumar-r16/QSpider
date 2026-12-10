package pec.sem_5.day5;

public class Employee {//Program6
	
	int id;
	String name;
	String loc;
	
	public Employee(int id) {
		this.id=id;
	}
	
	public Employee(String name) {
		this.name=name;
	}
	
	public Employee(int id,String name,String loc) {
		this.id=id;
		this.name=name;
		this.loc=loc;
	}
	
	public static void main(String[] args) {
		Employee e1=new Employee(101);
		Employee e2=new Employee("Raghu");
		Employee e3=new Employee(102,"Dhanish","Chennai");
		
		System.out.println(e1.id);
		System.out.println(e2.name);
		System.out.println(e3.id+e3.name+e3.loc);
	}

}
