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
