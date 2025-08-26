package in.dsa.program5;

import java.util.Scanner;

//Implement a program to calculate product of two integer values (a*b) using recursion
public class ProductCalculatorRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int a = sc.nextInt();
		System.out.println("Enter second number: ");
		int b = sc.nextInt();
		System.out.println("Product of " + a + " and " + b + " is: " + ProductCalculatorDemo.findProduct(a, b));
		sc.close();
	}

}
