package pec.sem_5.day18;

public class removeDupliateCharacter {
    public static void main(String[] args) {
        String s = "Programming";
        String sn = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if (sn.indexOf(ch) == -1) {
                sn = sn + ch;
            }
        }

        System.out.println("Original String: " + s);
        System.out.println("After removing duplicates: " + sn);
    }
}
