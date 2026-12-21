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

