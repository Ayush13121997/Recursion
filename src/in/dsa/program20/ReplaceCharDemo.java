package in.dsa.program20;

public class ReplaceCharDemo {

	public static String replaceChar(String s, int i) {
		
		if(i < 0) {
			return "";
		}
		char ch = s.charAt(i);
		if(ch == 'a') {
			return replaceChar(s, i - 1) + 'x';
		}
		else {
			return replaceChar(s, i - 1) + ch;
		}
		
	}

}
