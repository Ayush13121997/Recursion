package in.dsa.program15;

public class RemoveCharacter {

	public static String removeCharacter(String input, char ch) {
		
		if (input == null || input.isEmpty()) {
			return input; 
		}
		if (input.charAt(0) == ch) {
			return removeCharacter(input.substring(1), ch);
		}
		return input.charAt(0) + removeCharacter(input.substring(1), ch);
	}

}
