package practiceJava;
import java.util.Scanner;


public class SumOfTwoNumbers {
//	Question 2: Sum of Two Numbers
//	Write a Java program to take two integers as input and print their sum.
	public static void main(String[] args) {
		//input from the user
		Scanner scan = new Scanner(System.in);
		
		//input for a and b
		System.out.println("Enter a number for A:");
		int a  = scan.nextInt();
		System.out.println("Enter a number for B:");
		int b = scan.nextInt();
		
		//sum a and b
		int sum = a+b;
		//print sum
		System.out.println("Sum Of Two Number is :"+sum);
		
	}

}
