package in.dsa.program16;

//Implement a program to return a new String, where all the adjacent characters are seperated by a "*".
import java.util.Scanner;

public class CharacterAddRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String input = sc.nextLine();
		String result = CharacterAdd.addCharacter(input);
		System.out.println("String after adding '*': " + result);
		sc.close();

	}

}
