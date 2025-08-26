package in.dsa.program4;

import java.util.Scanner;

import in.dsa.program4.FactorialDemo;

//Implement a program to find factorial of the given number?

public class FactorialRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find its factorial: ");
		int number = sc.nextInt();
		
		System.out.println("Factorial of " + number + " is: " + FactorialDemo.findFactorial(number));
		
		sc.close();

	}

}
