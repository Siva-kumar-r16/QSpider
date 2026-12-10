# Q-Spider

## Java

01-12-2026

## this() Statement

- It is used to call the constructor of the same class.
- It helps in reducing repetition of code.

### Rules to use this()

- this() statement can be used only in the constructor body.
- this() call statement should be the first line inside the constructor body.
- Recursive call to this() statement is not allowed.
- If there are n number of constructors, then only n-1 this() statements are allowed.

**eg:-**

```java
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
```

```java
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
```

## Initialisation Block

- A special block used in Java to initialize data members.
- There are 2 types of initialization block:
  - Static initialization
  - Non-static initialization

### Static Initialization Block (SIB)

- It is declared using the static keyword.
- It is used to initialize static data members.
- We can initialise multiple static data members inside a single initialization block.
- It is executed subsequently by the class loader at the time of the class loading process.
- SIB will execute only once in the entire program lifetime.

### Non-Static Initialization Block (Non-SIB) / Instance Initialization Block

- Non-SIB are declared without the static keyword.
- Non-SIB are used to initialize non-static data members.
- In a single non-static initialisation block, we can initialise multiple non-static data members.
- In a class, we can declare multiple non-static initialisation blocks.
- Non-SIB are executed by the JVM.
- Non-SIB may be executed multiple times in the program lifetime. It depends on object creation.

**eg:-**

```java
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
```

## Difference between Static & Non-Static

| Static | Non-Static |
|---|---|
| A method declared using the static keyword is known as a static method. | A method declared without using the static keyword is known as a non-static method. |
| A static method can be invoked with the help of the class as well as an obj reference. | A non-static method can be invoked only with the help of an obj reference. |
| A static method can be invoked without creating an object. | A non-static method cannot be invoked without creating an object. |
| A block which belongs to a static method is known as a static context. | A block which belongs to a non-static method is known as a non-static context. |
| Inside the static context, we can only use static members of the same class directly without any reference. | Inside the non-static context, we can use both static & non-static members of the same class directly without any reference. |
| We cannot use this or super keyword inside the static context. | We can use this or super keyword inside the non-static context. |

**eg:-**

```java
package pec.sem_5.day6;

public class Beta {
	
	int a;
	static int b;
	
	public static  void test() {
		System.out.println("Test is executing");
	}
	
	public void disp(int b) {
		System.out.println("Display");
	}

}
```
