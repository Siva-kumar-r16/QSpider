# Q-Spider

## Java

03-12-2026

## Is A relationship

- The relationship between 2 objects similar to parent & child is known as Is A relationship.
- Where the child object is a specialized object & the parent object is a generalized object.

```text
Doctor                                  
+--------------------+                  +--------------------+
| dLNo               |                  | dLNo               |
| Name               |   <---- IS A --- | Name               |
| CNo                |                  | CNo                |
|--------------------|                  |--------------------|
| checkPulse()       |                  | checkPulse()       |
| checkBP()          |                  | checkBP()          |
|                    |                  | byPass()           |
+--------------------+                  +--------------------+
```

- In Java, we can achieve Is A relationship using inheritance.

## Inheritance

- It is a process of acquiring all the properties from one class to another class.
- The class whose properties are inherited is called as super class or parent class or base class.
- The class which inherits those properties is known as sub class or child class or derived class.

```text
[A]   Parent / Super / Base
 ^
 | IS A
 |
[B]   Child / Subclass / Derived
```

### How to achieve inheritance in Java

- We can achieve it by using 2 keywords:
  1. extends → 2 classes / 2 interfaces
  2. implements → interface & class

**eg :- extends**

**Parent.java**

```java
package pec.sem_5.day8.inheritence;

public class Parent {
	
	static int a=5;
	int b=8;
	
	public static void test() {
		System.out.println("tets is executing");
	}
	
	public void sample() {
		System.out.println("Sample is running");
	}

}
```

**Child.java**

```java
package pec.sem_5.day8.inheritence;

public class Child extends Parent {
	
	void display() {
		System.out.println(a);
		System.out.println(b);
		test();
		sample();
	}
	
	public static void main(String[] args) {
		System.out.println(a);
		Child c=new Child();
		System.out.println(c.b);
		c.sample();  
		test();
	}

}
```

### Understanding Inheritance with Static & Non-Static member

- Inside the static context of a subclass, we can use static members of the subclass & super class directly.
- Inside the non-static context of a subclass, we can use static members as well as non-static members of both super class & sub class directly.

### Members

| Members | | Inherit | Not-inherited |
|---|---|:---:|:---:|
| **Static members** | Variables | ✓ | |
| | Methods | ✓ | |
| | Blocks | | ✗ |
| **Non-Static members** | Variable | ✓ | |
| | Methods | ✓ | |
| | Block | | ✗ |
| | Constructor | | ✗ |

- Private members are not inherited.
- Advantages of Inheritance:
  - Code reusability
  - Generalization

### Reference Matrix

| Reference | Static members (Parent) | Static members (Child) | Non-Static members (Parent) | Non-Static members (Child) |
|---|:---:|:---:|:---:|:---:|
| Parent class Name | ✓ | ✗ | ✗ | ✗ |
| Child class Name | ✓ | ✓ | ✗ | ✗ |
| Parent obj ref | ✓ | ✗ | ✓ | ✗ |
| Child obj ref | ✓ | ✓ | ✓ | ✓ |

### Loading Process with inheritance

| When a child class is loaded | |
|---|---|
| If parent class exists in the memory | Only child class is loaded |
| If parent class doesn't exist in the memory | Parent class is loaded first, then child class is loaded |

**Program :-**

**Father.java**

```java
package pec.sem_5.day8.inheritence;

public class Father {
	
	int car;
	int aura;
	
	Father(int car){
		this.car=car;
	}
	Father(){
		
	}

}
```

**Son.java**

```java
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
```

## super() Call Statement

- Super calling statement is used to call super class constructor.
- It is used to initialize data members of parent class via sub class constructor.
- It is used to load non-static members of parent class into sub class object.

### Characteristics of super() statement

- Can be written only inside constructor.
- super() should be the first instruction inside the constructor body.
- We cannot use super() statement if this() statement is used.
- We can pass arguments to super() statement. It calls the parameterised constructor of the super class.
