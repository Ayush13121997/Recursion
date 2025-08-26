package in.dsa.program19;

public class CountCharDemo {

	public static int countChar(String s, char c, int index) {
		
		if(index < 0) {
			return 0;
		}
		if(s.charAt(index) == c) {
			return countChar(s, c, index - 1) + 1 ;
		}
		
		return countChar(s, c, index - 1);
	}

}
