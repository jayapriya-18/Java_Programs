package practiceJava;

public class FibonacciSeries{
	public static void main(String[] args) {

		// 0 1 2 3 4 5 6 7 8 9
		// n1 n2 n3=n1+n2
		// 0 1 1

		int n1 = 0, n2 = 1, n3;

		System.out.println(n1);				//initially print 1st value as 0
		System.out.println(n2);				//print 2nd value as 1

		for (int i = 0; i <= 10; i++) {		//for loop to iterate from 1 to 10 

			n3 = n1 + n2;					//add n1+n2 and store into n3 as 3rd value
			n1 = n2;						//assign n1 as n2
			n2 = n3;						//assign n2 as n3
			System.out.println(n3);			//print n3 each time further series except n1 and n2
		}
		
		
	}

}
