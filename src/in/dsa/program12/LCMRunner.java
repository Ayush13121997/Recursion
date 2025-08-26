package in.dsa.program12;

import java.util.Scanner;

public class LCMRunner {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter two numbers to find their LCM:");
		int a = sc.nextInt();
		int b = sc.nextInt();
		if (a <= 0 || b <= 0) {
			System.out.println("LCM is undefined for non-positive integers.");
			sc.close();
			return;
		}
	
		System.out.println("The LCM of " + a + " and " + b + " is: " + LCMDemo.lcm(a, b));
		sc.close();
	}

}
