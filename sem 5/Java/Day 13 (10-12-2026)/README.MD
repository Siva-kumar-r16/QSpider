# Q-Spider

## Java

10-12-2026

## Abstraction Practice Programs

### 1. Abstract class – Parking Slot

- `ParkingSlot` is an abstract class. It has non-abstract members (variables, constructor and `displayDetails()`) and one abstract method `calculateCharge(int hours)`.
- `BikeSlot` and `CarSlot` extend `ParkingSlot`, call the parent constructor using `super(...)` and override `calculateCharge()`.
- The object of the abstract class is not created directly; the parent reference holds the child object (upcasting).

**ParkingSlot.java**

```java
package pec.sem_5.day13;

public abstract class ParkingSlot {
    int slotNumber;
    String vehicleNumber;

    ParkingSlot(int slotNumber, String vehicleNumber) {
        this.slotNumber = slotNumber;
        this.vehicleNumber = vehicleNumber;
    }

    void displayDetails() {
        System.out.println("Slot Number : " + slotNumber);
        System.out.println("Vehicle Number : " + vehicleNumber);
    }

    abstract void calculateCharge(int hours);
}
```

**BikeSlot.java**

```java
package pec.sem_5.day13;

public class BikeSlot extends ParkingSlot {
    BikeSlot(int slotNumber, String vehicleNumber) {
        super(slotNumber, vehicleNumber);
    }

    @Override
    void calculateCharge(int hours) {
        int charge = hours * 10;
        System.out.println("Charge : " + charge);
    }
}
```

**CarSlot.java**

```java
package pec.sem_5.day13;

public class CarSlot extends ParkingSlot {
    CarSlot(int slotNumber, String vehicleNumber) {
        super(slotNumber, vehicleNumber);
    }

    @Override
    void calculateCharge(int hours) {
        int charge = hours * 20;
        System.out.println("Charge : " + charge);
    }
}
```

**MainClass.java**

```java
package pec.sem_5.day13;

public class MainClass {
    public static void main(String[] args) {
        ParkingSlot bike = new BikeSlot(1, "TN01AB1234");
        bike.displayDetails();
        bike.calculateCharge(3);

        System.out.println("================================");
        
        ParkingSlot car = new CarSlot(2, "TN02CD5678");
        car.displayDetails();
        car.calculateCharge(2);
    }
}
```

**o/p**

```text
Slot Number : 1
Vehicle Number : TN01AB1234
Charge : 30
================================
Slot Number : 2
Vehicle Number : TN02CD5678
Charge : 40
```

### 2. Interface – Discount Calculator

- `DiscountCalculator` is an interface with one abstract method `calculateDiscount(double amount)`.
- `FestivalDiscount`, `MemebrshipDiscount` and `RegularCustomer` implement the interface and give their own body to the method.
- In `MainClass2`, the interface reference holds the object of the implementation class chosen by the user (runtime polymorphism).

**DiscountCalculator.java**

```java
package pec.sem_5.day13;

public interface DiscountCalculator {
	
	double calculateDiscount(double amount);

}
```

**FestivalDiscount.java**

```java
package pec.sem_5.day13;

public class FestivalDiscount implements DiscountCalculator {

	public double calculateDiscount(double amount) {
		if(amount>2000.00)
			return amount * 0.20;
		else
			return amount * 0.10;
	}
}
```

**MemebrshipDiscount.java**

```java
package pec.sem_5.day13;

public class MemebrshipDiscount implements DiscountCalculator {

	public double calculateDiscount(double amount) {
		return amount * 0.15;
	}
}
```

**RegularCustomer.java**

```java
package pec.sem_5.day13;

public class RegularCustomer implements DiscountCalculator {

	public double calculateDiscount(double amount) {
		
		if (amount>5000.00)
			return amount * 0.5;
		else
			return amount*0;
	}
}
```

**MainClass2.java**

```java
package pec.sem_5.day13;

import java.util.Scanner;

public class MainClass2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter amount: ");
		double amount = sc.nextDouble();

		System.out.println("1. Festival Discount");
		System.out.println("2. Membership Discount");
		System.out.println("3. Regular Customer");
		System.out.print("Enter choice: ");
		int choice = sc.nextInt();

		DiscountCalculator d = null;

		switch (choice) {
		case 1:
			d = new FestivalDiscount();
			break;
		case 2:
			d = new MemebrshipDiscount();
			break;
		case 3:
			d = new RegularCustomer();
			break;
		default:
			System.out.println("Invalid choice");
		}

		double discount = d.calculateDiscount(amount);
		System.out.println("Discount: " + discount);
		System.out.println("Final Amount: " + (amount - discount));

		sc.close();
	}
}
```

**o/p**

```text
Enter amount: 5000
1. Festival Discount
2. Membership Discount
3. Regular Customer
Enter choice: 1
Discount: 1000.0
Final Amount: 4000.0
```

**o/p**

```text
Enter amount: 3000
1. Festival Discount
2. Membership Discount
3. Regular Customer
Enter choice: 2
Discount: 450.0
Final Amount: 2550.0
```

**o/p**

```text
Enter amount: 6000
1. Festival Discount
2. Membership Discount
3. Regular Customer
Enter choice: 3
Discount: 3000.0
Final Amount: 3000.0
```

**o/p** (invalid choice – `d` stays `null`)

```text
Enter amount: 100
1. Festival Discount
2. Membership Discount
3. Regular Customer
Enter choice: 9
Invalid choice
Exception in thread "main" java.lang.NullPointerException
```

### 3. Interface members

- An interface can have an abstract method, a `public static final` variable, a `static` method and a `default` method.

**Alpha.java**

```java
package pec.sem_5.day13;

public interface Alpha {
	
	public abstract void demo();
	public static final int a=18;
	
	public static void main(String[] args) {
	}
	
	default void test() {
	}

}
```
