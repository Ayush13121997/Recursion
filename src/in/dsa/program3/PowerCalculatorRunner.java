package in.dsa.program3;

import java.util.Scanner;

//Implement a program to calculate a^b (a to the power b)

public class PowerCalculatorRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter base (a): ");
		int a = sc.nextInt();
		System.out.println("Enter exponent (b): ");
		int b = sc.nextInt();
		int result = PowerCalculator.calculatePower(a, b);
		System.out.println(a + " raised to the power of " + b + " is: " + result);
		sc.close();

	}

}
