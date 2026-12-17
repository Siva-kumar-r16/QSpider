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
