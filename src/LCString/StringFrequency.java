package LCString;

public class StringFrequency {
	public static void main(String[] args) {
		String s="mahima";
		char [] ch=s.toCharArray();
		int[] freq=new int[256];
		for(int i=0;i<ch.length;i++) {
			char c=ch[i];
			freq[c]++;
		}
		for(int i=0;i<freq.length;i++) {
			if(freq[i]!=0) {
				System.out.println((char)i+"="+freq[i]);
			}
		}
	}
}
