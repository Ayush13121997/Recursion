package in.dsa.program15;


//Implement a program to remove the given character from a string

import java.util.Scanner;

public class RemoveCharacterRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String input = sc.nextLine();
		System.out.println("Enter character to remove:");
		char ch = sc.next().charAt(0);
		String result = RemoveCharacter.removeCharacter(input, ch);
		System.out.println("String after removing '" + ch + "': " + result);
		sc.close();

	}

}
