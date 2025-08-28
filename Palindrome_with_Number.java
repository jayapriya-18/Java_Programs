package practiceJava;

public class Palindrome_with_Number {
	public static void main(String[] args) {
		int num = 1221;
		int reversed = 0;
		while(num != 0 ) {
			int digit = num % 10;
			reversed = reversed*10+digit;
			num = num/10;
			
			
		}
		
		System.out.println(reversed);
		if(num == reversed) {
			System.out.println("Given Number is Palindrome");
			
		}
	}

}
