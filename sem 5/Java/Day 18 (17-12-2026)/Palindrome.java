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
