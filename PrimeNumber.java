package practiceJava;

public class PrimeNumber {						//prime number is starts from 2 ,it has only two distinct factors such as 1 and itself
	public static void main(String[] args) {
		int num = 6;
		boolean isPrime = true;

        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= num / 2; i++) {
//            	i = 2 → 29 % 2 = 1 → not 0 → continue
//
//            			i = 3 → 29 % 3 = 2 → continue
//
//            			i = 4 → 29 % 4 = 1 → continue
//
//            			i = 5 → 29 % 5 = 4 → continue
//
//            			i = 6 → 29 % 6 = 5 → continue
//
//            			i = 7 → 29 % 7 = 1 → continue
//
//            			i = 8 → 29 % 8 = 5 → continue
//
//            			i = 9 → 29 % 9 = 2 → continue
//
//            			i = 10 → 29 % 10 = 9 → continue
//
//            			i = 11 → 29 % 11 = 7 → continue
//
//            			i = 12 → 29 % 12 = 5 → continue
//
//            			i = 13 → 29 % 13 = 3 → continue
//
//            			i = 14 → 29 % 14 = 1 → continue
            	
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(num + " is a Prime Number.");
        } else {
            System.out.println(num + " is NOT a Prime Number.");
        }
	}

}
