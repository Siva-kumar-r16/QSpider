# Q-Spider

## Java

18-12-2026

## String Programs

### Character Frequency

- An array of size 256 stores the count of every character (the character is used as the index).
- The string is traversed again and each character is printed once with its count; the count is then set to 0 so that it is not printed again.

**CharFrequency.java**

```java
package pec.sem_5.day19;

import java.util.Scanner;

public class CharFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int[] arr = new int[256];

        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i)]++;
        }

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (arr[ch] != 0) {
                System.out.println(ch + ": " + arr[ch]);
                arr[ch] = 0; 
            }
        }
    }
}
```

**o/p**

```text
programming
p: 1
r: 2
o: 1
g: 2
a: 1
m: 2
i: 1
n: 1
```

### Longest Substring Without Repeating Characters

- Sliding window technique: the right pointer `r` adds a character to the window.
- While the character count is more than 1, the left pointer `left` moves ahead and removes characters from the window.
- The largest window size is stored in `maxLength`.

**Class.java**

```java
package pec.sem_5.day19;

import java.util.Scanner;

public class Class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int freq[] = new int[256];
        int left = 0;
        int maxLength = 0; 

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            freq[ch]++;

            while (freq[ch] > 1) {
                left++;
                freq[s.charAt(left - 1)]--;
            }

            int length = r - left + 1;
            maxLength = Math.max(length, maxLength);
        }

        System.out.println(maxLength); 
    }
}
```

**o/p**

```text
abcabcbb
3
```
