package in.dsa.program9;

import java.util.Scanner;

public class CountDigitRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to count the digits:");
		int n = sc.nextInt();
		int count = CountDigit.countDigits(n);
		System.out.println("The number of digits in " + n + " is: " + count);
		sc.close();

	}

}
