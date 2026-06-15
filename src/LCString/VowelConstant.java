package LCString;

public class VowelConstant {
	public static void countVowelConst(String s) {
		int vowel=0,constant=0;
		s=s.toLowerCase();
		char[] v= {'a','e','i','o','u'};
		for(char c:s.toCharArray()) {
			if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
				vowel++;
			else if(c>='a' && c<='z')
				constant++;
		}
		System.out.println("vowel "+vowel);
		System.out.println("constant "+constant);
	}
	public static void main(String[] args) {
		String s="faaaahhhhhhhhh";
		countVowelConst(s);
	}
}
