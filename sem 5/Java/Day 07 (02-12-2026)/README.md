# Q-Spider

## Java

02-12-2026

## Memory Management in Java

- In Java, all memory management operations will be done by JVM internally at the runtime.
- The JVM makes use of the following memory areas:
  - Class Area
  - Method Area
  - Heap Area
  - Stack Area

| | |
|---|---|
| Stack | Heap Area |
| Class Area | Method Area |

### Class Area

- All static members are loaded to the class area.
- Static members are loaded by the class area.
- Static members are loaded to the class area at the time of class loading.
- Static members are loaded only once in the entire program lifetime.
- Class area is also known as static pool.

### Heap Area

- All objects that are non-static members are loaded to heap.
- The non-static members are loaded by heap area by the JVM.
- The JVM loads non-static members during object creation.
- There may exist multiple copies of non-static members depending on the number of object creations.

### Method Area

- All method definitions are stored inside the method area.

### Stack Area

- All method execution in Java happens inside the stack area, hence it is known as execution memory area.

## Access Modifier

- Access modifier is used to control the accessibility of members.
- They are special modifiers used in Java programming to restrict the visibility of the members.
- We can use access specifiers while creating the members like:
  1. method
  2. constructor
  3. class
  4. variables

### Types of Access Modifier

- Private
- Protected
- default / Package
- Public

#### Note:

- In Java, we can use only public & default modifiers, but in the nested class for inner class we can use all access modifiers.

### Private Access Modifier

- It can only exist in the same class.

### Default / Package level Access Modifier

- Members with default / package level access modifier can only be accessed in the same package.
- When the program fails to provide an access modifier, it is considered as default / package level access modifier.

### Protected

- Members with protected modifier can be accessed directly from the package & access outside the package is controlled through inheritance.

### Public

- It can be accessed from anywhere in the object.

| Access Modifier | Restriction Level | Accessibility Level |
|---|---|---|
| Private | 4 | 1 |
| default | 3 | 2 |
| Protected | 2 | 3 |
| Public | 1 | 4 |

## Object Oriented Programming

- It is a design principle & it is one of the ways to write a program.
- Pillars of OOPS principles are:
  1. Encapsulation
  2. Inheritance
  3. Polymorphism
  4. Abstraction.

### Encapsulation

- The process of wrapping attributes (properties) or actions (behaviour) of an object together is known as encapsulation.
- The process of binding data members & member functions in a single unit is known as encapsulation.

```text
Encapsulation  {  +-------------------+
                  | Atm Id            |
                  | Atm loc           |   } Attributes / Properties
                  |-------------------|
                  | withdraw()        |
                  | deposite          |   } Action / behaviour
                  +-------------------+
```

#### How to achieve encapsulation in Java

- In Java, by using class we can achieve encapsulation.

#### Advantage of encapsulation

- data hiding

### Data Hiding

- The process of restricting the direct access & providing controlled access is known as data hiding.

#### Advantages of data hiding

1. Data Validation
2. Data Securing

#### Note:

- Data hiding is achieved by declaring private members.

**Program :-**

**Atm.java**

```java
public class Atm {
	private int balance;

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		if (balance > 0)
			this.balance = balance;
		else
			System.out.println("Invalid amount");
	}
}
```

**Withdraw.java**

```java
public class Withdraw {
	public static void main(String[] args) {
		Atm a1 = new Atm();
		a1.setBalance(100);
		System.out.println(a1.getBalance());
	}
}
```

#### Note

- In Java, for encapsulation Java bean class is the best example because if we create any variable inside a Java bean class it is mandatory to create a method.

### Java-bean class

- It is an example for 100% or perfect encapsulation.

#### Rules to create Java-bean class

- All data members must be private.
- Access to private data members via public setter & getter methods.
- No other method accepts getter & setter methods.
- Must have public default constructor.

#### getter Method

- Used to get data from private variable.

**Syntax :-**

```java
public returntype getVariableName() {
	return VariableName;
}
```

#### Setter Method

- Used to set data to private variable.

**Syntax :-**

```java
public void setVariableName(datatype VariableName) {
	this.VariableName = VariableName;
}
```

## Relationship

- The connection between 2 objects is known as relationship.

#### Type

1. has A relationship
2. is A relationship

### has A relationship

- If one object depends on another object, it is known as has A relationship.

```text
 +-----+   has a   +--------+
 | Car |---------->| engine |
 +-----+           +--------+
 demand            dependant
```

- has A relationship is a form of association in which one class acts as a container for the object of another class.

#### How to achieve has A relationship in Java

- We need to create the dependent object, then
- Create the blueprint for the depending object.
- Inside the depending class we should create the dependent class object reference variable.
