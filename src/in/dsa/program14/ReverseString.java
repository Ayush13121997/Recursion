package in.dsa.program14;

public class ReverseString {

	public static String reverse(String input) {
		
		if (input == null || input.isEmpty()) {
			return input; 
		}
		
		return reverse(input.substring(1)) + input.charAt(0);
	}

}
