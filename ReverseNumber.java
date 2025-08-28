package practiceJava;

public class ReverseNumber {
	public static void main(String[] args) {
		int num = 12345;  // Original number
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;      // Get the last digit
            reversed = reversed*10 + digit;  // Append digit to reversed
            num = num / 10;            // Remove last digit
        }

        System.out.println("Reversed Number: " + reversed);
		
	}

}
