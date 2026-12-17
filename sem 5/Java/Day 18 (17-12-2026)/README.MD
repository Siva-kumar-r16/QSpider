
# Q-Spider

## Java - Day 17

17-12-2026

## String Programs

### Count Uppercase and Lowercase letters

**CountUpperAndLowerCase.java**

```java
package pec.sem_5.day18;

public class CountUpperAndLowerCase {
    public static void main(String[] args) {
        String s = "Hello World";
        int uc = 0, lc = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'A' && ch <= 'Z')
                uc++;
            else if (ch >= 'a' && ch <= 'z')
                lc++;
        }
        System.out.println("uppercase count: " + uc);
        System.out.println("lowercase count: " + lc);
    }
}
```

**o/p**

```text
uppercase count: 2
lowercase count: 8
```

### Count Characters, Numbers and Special Characters

**CountWordNumberSpecial.java**

```java
package pec.sem_5.day18;
public class CountWordNumberSpecial {
    public static void main(String[] args) {
        String s = "abc2h@np32a  #";
        int c = 0, n = 0, sp = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                c++; 
            }
            
            else if (ch >= '0' && ch <= '9') {
                n++;
            }
           
            else {
                sp++;
            }
            
        }

        System.out.println("Characters: " + c);
        System.out.println("Numbers: " + n);
        System.out.println("Special Characters: " + sp);
    }
}
```

**o/p**

```text
Characters: 7
Numbers: 3
Special Characters: 4
```

### First Unique Character

**FirstUniqueCharacter.java**

```java
package pec.sem_5.day18;

public class FirstUniqueCharacter {
    public static void main(String[] args) {
        String s = "abcabefe";
        
        for (int i = 0; i < s.length(); i++) {
            int c = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j) && i != j) {
                    c++;
                }
            }
            if (c == 0) {
                System.out.println(s.charAt(i) + " is Unique character");
                break;
            }
        }
    }
    
    static boolean firstUniqueCharacter(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (s.indexOf(ch) == s.lastIndexOf(ch)) {
                System.out.println("unique: " + ch);
                return true; 
            }
        }
        return false;
    }
}
```

**o/p**

```text
c is Unique character
```

### Reverse a String

**Reverse.java**

```java
package pec.sem_5.day18;

public class Reverse {

	public static void main(String[] args) {
		String s1="Hello";
		StringBuffer sb=new StringBuffer(s1);
		System.out.println(sb.reverse());
	}
}
```

**o/p**

```text
olleH
```

### Reverse the words of a String

**InorderReverse.java**

```java
package pec.sem_5.day18;

public class InorderReverse {
	
	public static void main(String[] args) {
		String s="Java is fun",rev="";
		String arr[] = s.split(" ");
		
		for (int i=arr.length-1;i>=0;i--) {
			rev=rev+arr[i]+" ";
		}
		
		System.out.println(rev);
	}

}
```

**o/p**

```text
fun is Java 
```

### Palindrome

**Palindrome.java**

```java
package pec.sem_5.day18;

public class Palindrome {
    public static void main(String[] args) {
        String s = "mAlayalam";
        s = s.toLowerCase();
        
        StringBuffer rev = new StringBuffer(s);
        rev.reverse();
        String ns = rev.toString();
        
        if (s.equals(ns))
            System.out.println("Palindrome");
         
        else
            System.out.println("Not Palindrome");
    }
}
```

**o/p**

```text
Palindrome
```

### Decimal to Binary

**DecToBin.java**

```java
package pec.sem_5.day18;

import java.util.Scanner;

public class DecToBin {

    public static String decToBin(int num) {
        if (num == 0) {
            return "0";
        }
        
        String s = "";
        while (num > 0) {
            int rem = num % 2;
            s = rem + s;
            num = num / 2;
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();
        
        System.out.println("Binary: " + decToBin(num));
        sc.close();
    }
}
```

**o/p**

```text
Enter a decimal number: 10
Binary: 1010
```

## Class and Object

**Alpha.java**

```java
package pec.sem_5.day18;

public class Alpha {

	int a=10;
	void run() {
		System.out.println("fast running");
	}
}
```

**Gamma.java**

```java
package pec.sem_5.day18;

public class Gamma {
	public static void main(String[] args) {
		Alpha al=new Alpha();
		System.out.println(al.a);
		al.run();
	}
}
```

**o/p**

```text
10
fast running
```
