package LCString;

public class PangramString {
	public static boolean checkPangramString(String s) {
		s=s.toLowerCase();
		char[] ch=s.toCharArray();
		boolean[] present=new boolean[26];
		for(int i=0;i<ch.length;i++) {
			char c=ch[i];
			if(c>='a' && c<='z')
				present[c-'a']=true;
		}
		for(int i=0;i<present.length;i++) {
			if(present[i]==false) 
				return false;
		}
		return true;
	}
	public static void main(String[] args) {
		String s="The quick brown fox jumps over the lazy dog";
		System.out.println(checkPangramString(s));
	}
}
