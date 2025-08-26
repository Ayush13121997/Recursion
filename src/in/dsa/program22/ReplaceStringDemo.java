package in.dsa.program22;

public class ReplaceStringDemo {

	public static String replaceString(String s, int i) {
		
		if(i < 0) {
			return "";
		}
		
		if(i >= 1 && s.charAt(i - 1) == 'p' && s.charAt(i) == 'i') {
			return replaceString(s, i - 2) + "3.14";
		}
		else {
			return replaceString(s, i - 1) + s.charAt(i);
		}
		
	}

}
