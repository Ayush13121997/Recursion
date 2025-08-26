package in.dsa.program21;

import java.util.Scanner;

// IMP to count the number of times given string appeared in the original string

public class CountStringRunner {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String: ");
		
		String s = sc.nextLine();
		
		System.out.print("Enter a substring to be counted: ");
		
		String sub = sc.nextLine();
		
		int result = CountStringDemo.countString(s, sub, s.length() - 1);
		
		System.out.println("The number of times the given string appeared is: " + result);
		
	}
}
