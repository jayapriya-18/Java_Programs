package practiceJava;

public class Palindrome_with_String {
	public static void main(String[] args) {
		String word = "mam";
		String reversed="";
		
		for(int i = word.length()-1;i>=0;i--) {
			reversed = reversed + word.charAt(i);
			
		}
		  
	System.out.println(reversed);
	
	if(reversed.equals(word)){
		System.out.println("Given Word is Palindrome");
	}
	else {
		System.out.println("Given word is not palindrome");
	}
	
	}

}
