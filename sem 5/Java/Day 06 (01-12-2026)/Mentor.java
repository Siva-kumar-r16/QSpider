package pec.sem_5.day6;

public class Mentor {//Program1
	
	int id;
	int age;
	String name;
	
	Mentor(int id){
		this.id=id;
	}
	
	Mentor(int id,int age){
		this(id);
		this.age=age;
	}
	
	Mentor(int id,int age,String name){
		this(id,age);
		this.name=name;
	}
	
	

}
