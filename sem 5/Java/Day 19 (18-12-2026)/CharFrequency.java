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