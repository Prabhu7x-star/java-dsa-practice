package LCString;

public class StringEncription {

	public static void main(String[] args) {
		encription("abcde", 5);
		System.out.println((char)102);
	}
	static void encription(String s,int key) {
		char ch[]=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			char c=s.charAt(i);
			if((c+key)<='z') {
				ch[i]=(char)(ch[i]+key);
			}
			else {
				int limit='z'-c;
				int left=key-limit;
				char newchar=(char)('a'+left-1);
				ch[i]=newchar;
			}
		}
		System.out.println(new String(ch));
	}

}
