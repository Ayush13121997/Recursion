package in.dsa.program1;

import java.util.Scanner;
//Implement a program to print natural numbers from 1 to n

public class TestNaturalNumbers {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		System.out.println("Natural numbers from 1 to " + n + " are: ");
		Demo.printNaturalNumbers(n);
		sc.close();

	}

}
