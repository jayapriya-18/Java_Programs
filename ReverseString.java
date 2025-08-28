package practiceJava;

public class ReverseString {
	public static void main(String[] args) {
		
		String name = "Jayapriya";
	
//		//method 1 to reverse a string
		for(int i = name.length()-1;i>=0;i--) {
			System.out.println(name.charAt(i));   //charAt = Returns the character at given index
		}
			
		//method 2 to reverse a string
		char[] array = name.toCharArray();
		for(int j = array.length-1;j>=0;j--) {
			System.out.println(array[j]);		  //toCharArray = To split the string into character
		}
		
	}

}
		


