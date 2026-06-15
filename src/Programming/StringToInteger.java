package Programming;

public class StringToInteger {
	public static int stringToInteger(String s) {
		int i=0;
		int len=s.length();
		//remove spaces
		while(i<len && s.charAt(i)==' ') {
			i++;
		}
		
		//check digit
		int result=0;
		while(i<len) {
			for(char ch='0';ch<='9';ch++) {
				if(ch==s.charAt(i)) {
					int digit=s.charAt(i)-'0';
					result=result*10+digit;
				}
			}
			i++;
		}
		return result;
	}
	public static void main(String[] args) {
		System.out.println(stringToInteger("gedgh6- hfh8 2"));
	}
}
