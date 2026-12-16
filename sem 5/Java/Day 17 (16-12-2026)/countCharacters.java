package pec.sem_5.day17;

public class countCharacters {
	
	public static void main(String[] args) {
		String s="  Hell o";
		int count=0;
		for (int i=0;i<s.length();i++) {
			if (s.charAt(i)!=' ')
				count++;
		}
		System.out.println(count);
	}
}