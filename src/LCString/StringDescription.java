package LCString;

public class StringDescription {

	public static void main(String[] args) {
		description("fghij", 5);

	}
	static void description(String s,int key) {
		key%=26;
		char []ch=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			char c=s.charAt(i);
			if(c-key>='a') {
				ch[i]=(char)(ch[i]-key);
			}
			else {
				int limit=c-'a';
				int left=key-limit;
				char newchar=(char)('z'-left-1);
				ch[i]=newchar;
			}
			
		}
		System.out.println(new String(ch));
	}

}
