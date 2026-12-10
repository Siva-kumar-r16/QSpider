package Polymorphism;

public class SmithNumber {
	
	public static int sumofdigits(int num) {
		int sum=0;
		while(num>0) {
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
			
		}
		return sum;
	}
	public static boolean isSmith(int num) {
		int orginal=num;
		int psum=0;
		int i=2;
		
		while(num>1) {
			if(num%i==0) {
				psum=psum+sumofdigits(i);
				num=num/i;
				}
			else {
				i++;
			}
		}
		return sumofdigits(orginal)==psum;
		
	}

	public static void main(String[] args) {
		int n=666;
		System.out.println(isSmith(n));
		

	}

}
