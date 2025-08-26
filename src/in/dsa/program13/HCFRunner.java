package in.dsa.program13;

import java.util.Scanner;

public class HCFRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two numbers to find their HCF:");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		System.out.println("The HCF of " + a + " and " + b + " is: " + HCFDemo.hcf(a, b));
		
		sc.close();

	}

}
