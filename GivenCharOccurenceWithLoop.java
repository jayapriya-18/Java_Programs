package practiceJava;

public class GivenCharOccurenceWithLoop{
	public static void main(String[] args) {
		String name = "Jayapriya";
		char toFind = 'a';
		int count = 0;
		
		for(int i = 0;i<name.length();i++) {
			if(name.charAt(i) == toFind) {
				count++;
			}
		}
		
		System.out.println("Character '"+toFind+"' occur "+count+" times ");
		
	}

}
