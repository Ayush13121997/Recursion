package in.dsa.program18;

public class NestingDemo {

	public static String nestCheck(String s, int i, int j) {
		
		if(i > j) {
			return "true";
		}
		if(s.charAt(i) == '(' && s.charAt(j) == ')') {
			return nestCheck(s, i + 1, j - 1);
		}
		else {
			return "false";
		}
	}

}
