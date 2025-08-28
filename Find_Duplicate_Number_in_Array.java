package practiceJava;

public class Find_Duplicate_Number_in_Array {
//	public class DuplicateNumbers {
	    public static void main(String[] args) {
	        int[] arr = {1, 2, 3, 2, 4, 1};
	        
	        System.out.println("Duplicate elements:");
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == -1) continue; // skip visited
	            
	            boolean isDuplicate = false;
	            for (int j = i + 1; j < arr.length; j++) {
	                if (arr[i] == arr[j]) {
	                    isDuplicate = true;
	                    arr[j] = -1; // mark visited
	                }
	            }
	            if (isDuplicate) {
	                System.out.print(arr[i] + " ");
	            }
	        }
	    }
	}


