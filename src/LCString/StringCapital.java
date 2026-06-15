package LCString;

public class StringCapital {
	public static void main(String[] args) {
		String s1="SUMAN KUMAR";
		boolean capilatize=true;
		String s2="";
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			String s3=""+ch;
			if(capilatize) {
				s2+=s3.toUpperCase();
				capilatize=false;
			}
			else if(ch==' ') {
				s2+=ch;
				capilatize=true;
			}
			else {
				s2+=s3.toLowerCase();
			}
		}
		System.out.println(s2);
	}
}
