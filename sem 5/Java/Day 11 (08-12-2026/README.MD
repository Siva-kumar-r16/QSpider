# Q-Spider

## Java

08-12-2026

## has A relationship

has A relationship is classified into two types:

- Composition
- Aggregation

### Composition

- Composition is a strong form of association in which the contained object cannot exist without a container.

### Aggregation

- Aggregation is a weak form of association in which the contained object may exist without the container.

**eg:-** a department has a trainer

## instanceof Operator

- instanceof operator is used to check whether the one object contains the property of another object or not, and it returns a boolean value.

**eg:-**

**Employee.java**

```java
public class Employee {
	String name;
}
```

**Developer.java**

```java
public class Developer extends Employee {
	String code;
}
```

**Tester.java**

```java
public class Tester extends Employee {
	int test;
}
```

**Mainclass.java**

```java
public class Mainclass {
	public static void main(String[] args) {
		Employee e = new Developer();
		if (e instanceof Developer) {
			Developer d = (Developer) e;
			System.out.println(d.name);
			System.out.println(d.code);
		} else {
			System.out.println("Developer object is not there");
		}
		if (e instanceof Tester) {
			Tester t = (Tester) e;
			System.out.println(t.name);
			System.out.println(t.test);
		} else {
			System.out.println("Tester object is not there");
		}
	}
}
```

**o/p**

```text
null
null
Tester object is not there
```

## Polymorphism

- Polymorphism is derived from two words: Poly + morph
  - Poly means many
  - morph means forms
- One object showing different behaviours in its lifetime is known as polymorphism.
- There are two types of polymorphism:
  - Compile time polymorphism
  - Run time polymorphism

## Method Binding

- Before loading a method into the stack area, the JVM will join the method declaration and the method definition. This joining activity is known as method binding.
- The method binding activity is always done at the runtime by the JVM.
- The method binding decision may be taken either by the compiler at the compile time or by the JVM at the run time.

### Compile time Polymorphism

- Compile time polymorphism is done with the help of method overloading.
- In case of method overloading, the method binding decisions are taken by the compiler at compile time, hence it is known as compile time polymorphism.
- The compiler takes the method binding decision based on arguments.
- The binding decision taken by the compiler cannot be changed, hence it is also known as static polymorphism or static binding.
- In compile time polymorphism, the method binding decisions are taken at the compile time before the program starts execution, hence it is also known as early binding.

**eg:-**

**Flipkart.java**

```java
public class Flipkart {
	void payment() {
		System.out.println("COD");
	}

	void payment(String upi) {
		System.out.println("UPI Payment");
	}

	void payment(String id, String pwd) {
		System.out.println("Net banking");
	}

	public static void main(String[] args) {
		Flipkart f = new Flipkart();
		f.payment();
	}
}
```

**o/p**

```text
COD
```

### Run time Polymorphism

- Method overriding is used to achieve run time polymorphism.
- In run time polymorphism, the method binding decisions are taken by the JVM at the runtime.
- The JVM takes the decision based on the current object.
- The decision taken by the JVM can be changed, hence it is also known as dynamic polymorphism or dynamic binding.
- The method binding decisions are taken during program execution, hence it is also known as late binding.

## Method Overriding

- Method overriding is a process of inheriting the method from the parent class and changing its implementation in the child class.
- We cannot override static method, private method, final method.
  - We cannot override a static method because static members are the permanent members of the class.
  - We cannot override a private member because private members are not accessible outside the class body.
  - We cannot override final members because final members are the permanent members of the class.
