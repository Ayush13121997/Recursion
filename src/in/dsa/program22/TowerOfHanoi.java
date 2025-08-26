package in.dsa.program22;

public class TowerOfHanoi {
	
	public static void solveTowerOfHanoi(int n, String source, String helper, String destination) {
		// Base case
		if (n == 1) {
			System.out.println("Move disk 1 from " + source + " to " + destination);
			return;
		}
		// Recursive case
		solveTowerOfHanoi(n - 1, source, destination, helper);
		System.out.println("Move disk " + n + " from " + source + " to " + destination);
		solveTowerOfHanoi(n - 1, helper, source, destination);
	}

}
