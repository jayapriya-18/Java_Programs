package practiceJava;

public class SwapTwoNumbersWithoutThird {
//Question 6: Swap Two Numbers Without Third Variable
//Problem: Write a program to swap two numbers without using a third variable.
	public static void main(String[] args) {
		int a = 5;
		int b = 10;
		
		a = a+b;  //15 
		b = a-b;  //5
		a = a-b;  //10
		
		System.out.println("A = "+a);
		System.out.println("B = "+b);
		
	}
	

}
