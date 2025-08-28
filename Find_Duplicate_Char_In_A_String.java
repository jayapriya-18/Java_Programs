package practiceJava;

public class Find_Duplicate_Char_In_A_String {
	public static void main(String[] args) {
		
														// 1) Declares a public class named 'DuplicateCharacters'.
														// 2) Program entry point: JVM starts executing from here.
		        String str = "programmingp";                // 3) Create an immutable String with value "programming".

		        char[] chars = str.toCharArray();          // 4) Copy the string’s characters into a new char[] array.
		                                                   //    Example: ['p','r','o','g','r','a','m','m','i','n','g']

		        System.out.println("Duplicate characters:"); // 5) Print a header line.

		        for (int i = 0; i < chars.length; i++) {   // 6) Outer loop: pick each character by index i (0..n-1).
		            if (chars[i] == ' ') continue;         // 7) If this slot is a space, skip it.
		                                                   //    (We’ll use ' ' as a "visited" marker later.)

		            boolean isDuplicate = false;           // 8) Flag to remember if chars[i] had any matching copy later.

		            for (int j = i + 1; j < chars.length; j++)   { // 9) Inner loop: compare current char with the rest (i+1..n-1).
		                if (chars[i] == chars[j]) {        // 10) If a match is found, we’ve detected a duplicate.
		                    isDuplicate = true;            // 11) Set flag so we know to print chars[i] once.
		                    chars[j] = ' ';                // 12) Mark the later duplicate position as visited using a space.
		                                                   //     This prevents printing the same character again in future i’s.
		                }
		            }

		            if (isDuplicate) {                     // 13) After checking all j’s, print the character once if duplicated.
		                System.out.print(chars[i] + " ");  // 14) Print the duplicate character followed by a space (no newline).
		            }
		        }                                          // 15) End of outer loop.

		    }                                              // 16) End of main method.
		                                                 // 17) End of class.

	}


