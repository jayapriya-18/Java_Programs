package practiceJava;

public class Print1To10Table {
	public static void main(String[] args) {
		for(int i = 1;i<=10;i++) {
			
			System.out.println("----------------");
			System.out.println("Table no : "+i );
			System.out.println("----------------");
			
			for(int j=1;j<=10;j++) {
//				1*1=1
//				1*2=2
//				1*3=3
				System.out.println(j +" * "+i+ " = "+i*j);
				
				
			}
			
			
		}
	}

}
