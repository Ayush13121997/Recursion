package in.dsa.program21;

public class CountStringDemo {

	public static int countString(String s, String sub, int i) {
		
		if(i < sub.length() - 1) {
			return 0;
		}
		if(s.substring(i - sub.length() + 1, i + 1).equals(sub)) {
			return countString(s, sub, i - sub.length()) + 1;
		}
		else {
			return countString(s, sub, i - 1);
		}
	}

}
