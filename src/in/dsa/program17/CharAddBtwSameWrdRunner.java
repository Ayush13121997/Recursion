package in.dsa.program17;

import java.util.Scanner;

public class CharAddBtwSameWrdRunner {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string:");
		
		String input = sc.nextLine();
		
		String result = CharAddBtwSameWrd.addCharacter(input , input.length() - 1);
		
		System.out.println("result: " + result);
		
		sc.close();
	}

}
