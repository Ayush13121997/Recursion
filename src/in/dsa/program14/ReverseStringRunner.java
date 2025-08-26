package in.dsa.program14;

// Implement a program to reverse a string using recursion

import java.util.Scanner;

public class ReverseStringRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string to reverse:");
		
		String input = sc.nextLine();
		
		String reversedString = ReverseString.reverse(input);
		
		System.out.println("Reversed String: " + reversedString);
		
		sc.close();
	}

}
