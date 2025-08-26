package in.dsa.program2;

import java.util.Scanner;

//Implement a program to calculate sum of 'n' natural numbers

public class SumNaturalNumbersTest {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		int sum = SumNaturalNumbersDemo.calculateSum(n);
		System.out.println("Sum of first " + n + " natural numbers is: " + sum);
		sc.close();

	}

}
