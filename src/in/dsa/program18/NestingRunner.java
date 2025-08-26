package in.dsa.program18;

// Implement a program to return true if a string nesting of zero or more pairs of ()

import java.util.Scanner;

public class NestingRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String: ");
		
		String s = sc.nextLine();
		
		System.out.println("The nested String is: " + NestingDemo.nestCheck(s , 0 , s.length() - 1));
		
		sc.close();
		
	}

}
