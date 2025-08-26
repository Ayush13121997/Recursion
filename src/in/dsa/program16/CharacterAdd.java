package in.dsa.program16;

public class CharacterAdd {

	public static String addCharacter(String input) {
		
		if (input == null || input.isEmpty()) {
			return input; 
		}
		
		if (input.length() == 1) {
			return input; // Base case: single character, no addition needed
		}
		
		// Recursive case: add '*' between the first character and the rest of the string
		return input.charAt(0) + "*" + addCharacter(input.substring(1));
	}

}
