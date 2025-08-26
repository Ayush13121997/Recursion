package in.dsa.program17;

public class CharAddBtwSameWrd {

	public static String addCharacter(String input , int index) {
		
		if (input == null || input.isEmpty()) {
			return input; // Handle null or empty string
		}
		if (index == 0) {
			return String.valueOf(input.charAt(0)); // Base case: return the first character
		}
		
		if(input.charAt(index) == input.charAt(index - 1)) {
			// Recursive case: add '*' between the same characters
			return addCharacter(input, index - 1) + "*" + input.charAt(index);
		}
		else {
			// If characters are not the same, just continue with the recursion
			return addCharacter(input, index - 1) + input.charAt(index);
		}
		
	
	}

}
