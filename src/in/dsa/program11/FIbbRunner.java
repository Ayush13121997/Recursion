package in.dsa.program11;

import java.util.Scanner;

public class FIbbRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		for (int i = 0; i <= n; i++) {
			System.out.print(FIbbDemo.fib(i) + " ");
		}
		sc.close();
	}
}
