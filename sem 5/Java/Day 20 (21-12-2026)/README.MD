# Coding Practice – 21-12-2026

All 5 solutions passed all test cases (10/10 each).

| # | Question | Marks |
|---|---|---|
| 1 | String Q9 – Anagram Check | 10/10 |
| 2 | String Q10 – Pangram | 10/10 |
| 3 | Count Vowels and Consonants | 10/10 |
| 4 | String Q8 – Longest Substring Without Repeating Characters | 10/10 |
| 5 | Slowest Key | 10/10 |

## 1. String Q9 – Anagram Check

Checks whether two strings contain the same characters with the same counts. A count array of 256 is incremented for the first string and decremented for the second; if every count is 0 the answer is `true`.

**Solution.java**

```java
import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner  sc=new Scanner(System.in);
        String a=sc.nextLine();
        String b=sc.nextLine();
        int arr[] = new int[256];
        if (a.length()!=b.length()){
            System.out.println(false);
            return;
        }
        for (int i=0;i<a.length();i++){
            arr[a.charAt(i)]++;
            arr[b.charAt(i)]--;
        }

        for(int i:arr){
            if(i!=0){
                System.out.println(false);
                return;
            }
        }
        System.out.println(true);
    }
}
```

**Input**

```text
listen
silent
```

**Output**

```text
true
```

## 2. String Q10 – Pangram

Checks whether a sentence uses every letter from a to z at least once. A 26-size count array is filled (spaces skipped); if any count is 0 the answer is `Not Pangram`.

**Solution.java**

```java
import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        String s=sc.nextLine();
        s=s.toLowerCase();
        int arr[]=new int[26];

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=' '){
                arr[s.charAt(i)-'a']++;
            }
        }
        
        for(int i : arr){
            if(i==0){
                System.out.println("Not Pangram");
                return;
            }
        }
        System.out.println("Pangram");
    }
}
```

**Input**

```text
The quick brown fox jumps over the lazy dog
```

**Output**

```text
Pangram
```

## 3. Count Vowels and Consonants

Counts vowels and consonants in a string (case-insensitive, non-letters ignored). The vowel count is printed first, then the consonant count.

**Solution.java**

```java
import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        s=s.toLowerCase();

        int c=0,v=0;

        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            if( a=='a'||a=='e'||a=='i'||a=='o'||a=='u'){
                v++;
            }
            else if(a>='a' && a<='z'){
                c++;
            }
        }
        System.out.println(v);
        System.out.println(c);

    }
    
}
```

**Input**

```text
Hello World
```

**Output**

```text
3
7
```

## 4. String Q8 – Longest Substring Without Repeating Characters

Sliding window: the right pointer `r` adds a character; while its count is more than 1, the left pointer moves ahead and removes characters. The largest window size is printed.

**Solution.java**

```java
import java.util.Scanner;
public class Solution{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        String s=sc.nextLine();
        int freq[] = new int[256];
        int left=0;
        int maxLength=0;
        for(int r=0;r<s.length();r++){

            char ch=s.charAt(r);
            freq[ch]++;

        while(freq[ch]>1){
            left++;
            freq[s.charAt(left-1)]--;
        }
        int length=r-left+1;
        maxLength=Math.max(length,maxLength);
    }
    System.out.println(maxLength);
        
    }
}
```

**Input**

```text
abcabcbb
```

**Output**

```text
3
```

## 5. Slowest Key

The duration of each key press is `releaseTimes[i] - releaseTimes[i-1]` (the first key uses `releaseTimes[0]`). The key with the longest duration is returned; on a tie, the lexicographically larger key wins.

**Solution.java**

```java
public class Solution{

    public char slowestKey(int[] releaseTimes, String keysPressed)
    {
        int max=releaseTimes[0];
        char key=keysPressed.charAt(0);
        for(int i=1;i<keysPressed.length();i++){
                int temp=releaseTimes[i]-releaseTimes[i-1];
                char tempChar=keysPressed.charAt(i);

                if(temp>max || (temp==max && tempChar>key)){
                    max=temp;
                    key=tempChar;
                }
            }
            return key;
        }
    }
```

**Input**

```text
releaseTimes = [9, 29, 49, 50], keysPressed = "cbcd"
```

**Output**

```text
c
```
