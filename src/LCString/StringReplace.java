package LCString;

public class StringReplace {
	public static void main(String[] args) {
		String s="Prabhu prasad";
		String s2="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch==' ') {
				ch='-';
			}
			s2+=ch;
		}
		System.out.println(s2);
	}
}
