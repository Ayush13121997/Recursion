package in.dsa.program19;

import java.util.Scanner;

public class CountCharRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String: ");
		
		String s = sc.nextLine();
		
		System.out.print("Enter a character to be counted: ");
		
		char c = sc.next().charAt(0);
		
		System.out.println("The character " + c + " appears " + CountCharDemo.countChar(s, c, s.length()-1) + " times in the String.");

	}

}
