package in.dsa.program22;

import java.util.Scanner;

public class TowerOfHanoiRunner {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter number of disks: ");
		
		int numberOfDisks = scanner.nextInt();
		
		 TowerOfHanoi.solveTowerOfHanoi(numberOfDisks, "S", "H", "D");
		 
		 scanner.close();
	}

}
