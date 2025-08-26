package in.dsa.program6;

import java.util.Scanner;

public class PrimeCheckRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check if it is prime:");
		int n = sc.nextInt();
		if (PrimeCheckDemo.isPrime(n, n / 2)) {
			System.out.println(n + " is a prime number.");
		} else {
			System.out.println(n + " is not a prime number.");
		}
		sc.close();
	}

}
