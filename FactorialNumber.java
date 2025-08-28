package practiceJava;

public class FactorialNumber {
	public static void main(String[] args) {
		
		int temp = 1;
		for(int i = 5;i>=1;i--) {
			//5*4*3*2*1 = 120
			temp = temp*i;	
		}	
		
		System.out.println(temp);
		
		
	}

}
