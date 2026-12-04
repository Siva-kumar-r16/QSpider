# Q-Spider

## Java

04-12-2026

## Super Keyword

- It is a keyword which is used to access static & non-static members of the parent class from the child class non-static context.
- If super class & sub class members are having the same identifier, then we can differentiate super class members by using super keyword.

**eg:-**

**Father.java**

```java
package pec.sem_5.day9;

public class Father {
	
	String name="Mohan";
}
```

**Son.java**

```java
package pec.sem_5.day9;

public class Son extends Father {
	
	String name="Aman";
	
	void display() {
		System.out.println("Father name is "+ super.name);
		System.out.println("Son name is "+ this.name);
	}
	public static void main(String[] args) {
		Son s =new Son();
		s.display();
	}

}
```

**o/p**

```text
Father name is Mohan
Son name is Aman
```

### Difference between super() & super keyword

| super() | super keyword |
|---|---|
| It is used to call only the constructor of the parent class from the child class. | It is used to access variables & methods of the parent class from the child class. |
| It can be used only inside the constructor body. | It can be used inside any non-static context. |

### Difference between this() & super()

| super() | this() |
|---|---|
| It can be added in all the constructors of the class. | It can be added in only n-1 constructors of the class. |
| The compiler will implicitly add a no-argument super class call statement to the constructor that doesn't have a this() statement. | The compiler doesn't add this() implicitly. |

## Types of Inheritance

1. Single level Inheritance
2. Multi-level Inheritance
3. Hierarchical Inheritance
4. Multiple Inheritance
5. Hybrid Inheritance

### Single level Inheritance

- If one class is derived from only one parent class, it is known as single level inheritance.
- Inheritance of only one level is known as single level inheritance.

```text
[A]   A        (Parent)
 ^
 |
[B]   A + B    (Child)
```

**eg:-**

**Employee.java**

```java
package pec.sem_5.day9;

public class Employee {
	
	void meeting() {
		
		System.out.println("Attending meeting");
		
	}

}
```

**Developer.java**

```java
package pec.sem_5.day9;

public class Developer extends Employee {
	
	void code() {

		System.out.println("Writing Code");
		
	}

}
```

**Mainclass.java**

```java
package pec.sem_5.day9;

public class Mainclass {

	public static void main(String[] args) {
		Developer d=new Developer();
		d.meeting();
		d.code();
		Employee e=new Employee();
		e.meeting();
		//e.code();
	}
}
```

**o/p**

```text
Attending meeting
Writing Code
Attending meeting
```

### Multi-level Inheritance

- If a class is derived from a class which is already derived from another class, it is known as multi-level inheritance.
- Inheritance of more than 1 level is multi-level inheritance.

```text
[A]   A
 ^
 |
[B]   A + B
 ^
 |
[C]   A + B + C
```

**eg:-**

**Person.java**

```java
package pec.sem_5.day9;

public class Person {
	
	void eat() {
		System.out.println("Eating");
	}

}
```

**Emp.java**

```java
package pec.sem_5.day9;

public class Emp extends Person{
	
	void meeting() {
		System.out.println("Meeting");
	}

}
```

**Dev.java**

```java
package pec.sem_5.day9;

public class Dev extends Emp {
	
	void code() {
		System.out.println("Developing Software");
	}

}
```

**MainClass2.java**

```java
package pec.sem_5.day9;

public class MainClass2 {
	
	public static void main(String[] args) {
		Dev d =new Dev();
		Emp e = new Emp();
		d.code();
		d.eat();
		d.meeting();
		e.meeting();
		e.eat();
	}

}
```

**o/p**

```text
Developing Software
Eating
Meeting
Meeting
Eating
```

### Hierarchical Inheritance

- If a number of subclasses are derived from only one super class, it is known as hierarchical inheritance.
- If a parent class has more than one child of the same level, then it is known as hierarchical inheritance.

```text
        [A]
       ^   ^
 A + B |   | A + C
     [B]   [C]
```

**eg:-**

**Employe.java**

```java
package pec.sem_5.day9;

public class Employe {
	
	void login() {
		System.out.println("Login to System");
	}

}
```

**develpe.java**

```java
package pec.sem_5.day9;

public class develpe extends Employe {
	
	void develop() {
		System.out.println("Developing  application");
	}

}
```

**Tester.java**

```java
package pec.sem_5.day9;

public class Tester extends Employe {
	
	void test() {
		System.out.println("Testing the Application");
	}

}
```

**MainClass3.java**

```java
package pec.sem_5.day9;

public class MainClass3 {
	
	public static void main(String[] args) {
		
	develpe d = new develpe();
	Tester t = new Tester();
	
	d.login();
	t.login();
	d.develop();
	t.test();
	
	}
	

}
```

**o/p**

```text
Login to System
Login to System
Developing  application
Testing the Application
```

### Multiple Inheritance

- If one sub class inherits the properties of super class or parent class, it is known as multiple inheritance.
- If a sub class is derived from more than one parent in the same level, it is known as multiple inheritance.

```text
[A]     [B]
   ^   ^
    \ /
    [C]
```

#### Limitation of Multiple Inheritance

- Multiple inheritance has a problem known as the diamond problem.
- Due to the diamond problem, we can't implement multiple inheritance using classes.
- In Java, we can achieve multiple inheritance with the help of interface.

#### Diamond Problem

- In Java, every sub class constructor will call the super class constructor, but during multiple inheritance the sub class constructor is confused about which super class constructor to call.

### Hybrid Inheritance

- Combination of multiple inheritance & hierarchical inheritance is known as hybrid inheritance.
- In Java, we cannot achieve hybrid inheritance because it uses multiple inheritance. We can achieve it using class & interface.

```text
[A]       [B]
   ^     ^
    \   /
     [C]
    ^   ^
   /     \
 [D]     [E]
```
