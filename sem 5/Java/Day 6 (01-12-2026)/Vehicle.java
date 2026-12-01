package pec.sem_5.day6;

public class Vehicle {//Program2
	
	String brand;
	String model;
	String fuelType;
	double price;
	
	Vehicle(){
		
	}
	
	Vehicle(String brand){
		this.brand=brand;
	}
	
	Vehicle(String brand,String model){
		this(brand);
		this.model=model;
	}
	
	Vehicle(String brand,String model,String fuelType,int price){
		this(brand);
		this.fuelType=fuelType;
		this.price=price;
	}
	
	public static void main(String[] args) {
		
	}

}
