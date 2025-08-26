package in.dsa.program7;

import java.util.Scanner;

public class SumOfDigitsRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find the sum of its digits:");
		int n = sc.nextInt();
		System.out.println("The sum of the digits of " + n + " is: " + SumOfDigitsDemo.sumOfDigits(n));
		sc.close();

	}

}
