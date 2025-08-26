package in.dsa.program22;

import java.util.Scanner;

//IMP to replace the given string with new string

public class ReplaceStringRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String: ");
		
		String s = sc.nextLine();
		
		String result = ReplaceStringDemo.replaceString(s,s.length()-1);
		
		System.out.println("The new String is: " + result);
		
		sc.close();

	}

}
