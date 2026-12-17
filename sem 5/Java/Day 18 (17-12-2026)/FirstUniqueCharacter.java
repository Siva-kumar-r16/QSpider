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
