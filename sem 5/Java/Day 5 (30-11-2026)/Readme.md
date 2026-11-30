# Q-Spider

## Java

30-11-2026

## Constructor

### Default Constructor

- If Programmer failed to create a constructor, compiler will create it and it is known as default constructor
- default constructor provides default initialization for the non-static member of class.

**eg:-**

```java
package pec.sem_5.day5;

public class Program1 {
	
	int id;
	double price;
	
	public static void main(String[] args) {

		Program1 p1 = new Program1();
		p1.id=101;
		p1.price=100.0;
				
		Program1 p2= new Program1();
		p2.id=102;
		p2.price=100;
		
		System.out.println(p1.id);
		System.out.println(p2.id);
		
	}

}
```

### User-defined constructor.

- The constructor which is defined by the Programmer is known as Parameterised constructor or default constructor
- Parameterised constructor are of 2 types.

### 1. No argument constructor / zero argument

- A constructor which does not have a formal argument is known as No argument constructor

**eg:-**

```java
package pec.sem_5.day5;

public class Program2 {
	
	int id;
	double price;
	
	public Program2() {
		id=101;
		price=200;
		
	}
	
	public static void main(String[] args) {

		Program2 p1=new Program2();
		Program2 p2=new Program2();
		
		System.out.println(p1.id);
		System.out.println(p2.id);
		
	}

}
```

### Parameterised Constructor

- Constructor which is having formal argument is known as Parameterised Constructor

#### Advantage

- It is used to initialize object variable at the time of object creation

**eg:-**

```java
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
```

### this Keyword & its use

- If the name of local variable & object variable is same then this keyword is necessary.
- If the name of local variable & object variable is different this will `[UNCLEAR IN SOURCE]` without this keyword
- this is a keyword, actually it is a non-static variable which is always have the address of current object.

**eg:-**

```java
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
```

```java
package pec.sem_5.day5;

public class Mobile {//Program5
	
	String brand;
	int ram;
	int battery;
	
	Mobile(String brand,int ram,int battery){
		this.brand=brand;
		this.ram=ram;
		this.battery=battery;
	}
	
	public static void main(String[] args) {
		
	}

}
```

#### Note:

- we can use default constructor when we want to create object but we are not bothered about initialization.
- we can use 0 (zero) argument constructor when we wants to create object with same value
- we can use Parameterized constructor when we wants to create object & initialize with different values for each value.

### Constructor overloading

- Constructor overloading is a concept of declearing multiple constructor inside a same class with different argument list
- to do constructor overloading we can change the argument list in 3 ways
  - type of argument
  - length of argument
  - sequence of argument.
- Constructor overloading can be used to create object of same class but with different capabilities

**Program :**

```java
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
```

```java
package pec.sem_5.day5;

public class Laptop { // Program7
    String color;
    int gen;
    double price;

    public Laptop(int gen) {
        this.gen = gen;
    }

    public Laptop(String color) {
        this.color = color;
    }

    public Laptop(int gen, String color, double price) {
        this.gen = gen;
        this.color = color;
        this.price = price;
    }

    public static void main(String[] args) {
        Laptop l1 = new Laptop(12);
        Laptop l2 = new Laptop("Silver");
        Laptop l3 = new Laptop(13, "Black", 65000.0);

        System.out.println("Gen: " + l1.gen);
        System.out.println("Color: " + l2.color);
        System.out.println("Gen: " + l3.gen + ", Color: " + l3.color + ", Price: " + l3.price);
    }
}
```

### Constructor chaining

- The process of 1 constructor calling another constructor is known as constructor chaining.
- we can achieve constructor chaining with the help of
  1. this() statement
  2. super() statement.
