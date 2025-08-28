package practiceJava;

public class EvenOrOdd {
//	Question 3: Even or Odd
//Write a Java program to check if a given number is even or odd.
	public static void main(String[] args) {
		int GivenNumber = 3;
		if(GivenNumber % 2 == 0) {
			System.out.println("The Given Number "+ GivenNumber +" is Even");
		}
		else {
			System.out.println("The Given Number "+ GivenNumber +" is Odd");
		}
	}

}
