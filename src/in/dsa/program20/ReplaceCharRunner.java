package in.dsa.program20;

import java.util.Scanner;

//IMP to replace the given old character with new character in the original string

public class ReplaceCharRunner {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String: ");
		
		String s = sc.nextLine();
		
		String result = ReplaceCharDemo.replaceChar(s,s.length()-1);
		
		System.out.println("The new String is: " + result);
		
		sc.close();
		
	}

}
