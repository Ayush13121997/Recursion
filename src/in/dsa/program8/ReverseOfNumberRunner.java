package in.dsa.program8;

import java.util.Scanner;

//Implement a program to calculate reverse of the given number

public class ReverseOfNumberRunner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find its reverse:");
		int n = sc.nextInt();
		int len = (String.valueOf(n)).length();
		int reversedNumber = ReverseOfNumberDemo.reverse(n ,len);
		System.out.println("The reverse of " + n + " is: " + reversedNumber);
		sc.close();

	}

}
