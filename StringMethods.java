package practiceJava;
//learning string methods
public class StringMethods {
	public static void main(String[] args) {
		//1.Find String Length "Java" - Find No.of.Character in a string
		String str = "Java";
		System.out.println(str.length());
		
		//2.charAt(index) = Returns the character at given index
		String str1 = "Vpriya";
		System.out.println(str1.charAt(0));
		
		//3.SubString(Start,end) - Returns the part of string from start index to end index-1
		String str2 = "Jayapriya";
		System.out.println(str2.substring(0,4));
		
		//4.Convert Lowercase to Uppercase
		String str3 = "JAYAPRIYA";
		System.out.println(str3.toLowerCase());
		
		//5.Convert Uppercase to LowerCase
		String str4 = "jayapriya";
		System.out.println(str4.toUpperCase());
		
		//6.trim - remove begining extra space and ending extra space(leading and trailing)
		String str5 = "      Hello    World     ";
		System.out.println(str5.trim());
		
		//7.equals() - compare two strings (case sensitive)
		String str6 = "Java";
		String str7 = "java";
		System.out.println(str6.equals(str7));
		
		//8.equalIgnoreCase - Compare Two String (incase-sensitive)
		System.out.println(str6.equalsIgnoreCase(str7));
		
		//9.Contains() - check if a string contains specific sequence of characters
		String str8 = "Hi iam jayapriya coming  from cdm";
		System.out.println(str8.contains("priya"));
		
		//10.replace(old,new) - replace all occurences of a character or word
		String str9 = "Hi Iam Jayapriya from cdm kaka";
		System.out.println(str9.replace("Iam","nathan" ));
		
		//11.indexOf() - find the 1st occurence of char in a string
		String str10 = "Jayapriya";
		System.out.println(str10.indexOf("a"));
		
		//12.lastIndexOf() - find the last occurence of char in a string
		System.out.println(str10.lastIndexOf("y"));
		
		//split() - split the string into an array based on delimeter
		String str11 = "Hi iam jaya priy a";
		String[] split = str11.split(" ");
		for(String Splits : split) {
			System.out.println(Splits);
		}
	}}