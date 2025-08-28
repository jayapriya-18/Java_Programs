package practiceJava;

public class ArmstrongNumber {
	public static void main(String[] args) {
		int originalnum = 153;
		int num = 153;						

//armstrong number is sum of each digit is raised to the power of its total digits  153  
//153 = 	(1 power 3 )+ (5 power 3) +( 3 power 3)
		
		int bum = 0;
	
		while(num != 0) {
			int digit = num%10;     //3 //5 //1    
			bum  = bum+digit*digit*digit;  //0+3*3*3=27,27+5*5*5=152,152+1*1*1 = 153
			num = num/10;
			
		}
		
		System.out.println(bum);
		
		if(originalnum == bum) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
		
		
	}

}
