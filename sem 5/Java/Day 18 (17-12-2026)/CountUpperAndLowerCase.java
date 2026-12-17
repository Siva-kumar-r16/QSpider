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
