package practiceJava;

public class practice {
	public static void main(String[] args) {
		
//		String name = "Java Programming";
//		System.out.println(name.length());
//		System.out.println(name.toLowerCase());
//		System.out.println(name.toUpperCase());
//		
//		String greet = "HelloWorld";
//		System.out.println(greet.charAt(4));
//		System.out.println(greet.lastIndexOf("o"));
//		
		String split = "The bird is flying";
		String[] arr = split.split(" ");
		for(int i = 0;i<=arr.length-1;i++){
			if(i%2 != 0) {
				System.out.println(arr[i]);
			}
			
		}
		
		
		
		

	}
}

		