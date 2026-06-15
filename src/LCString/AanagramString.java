package LCString;

import java.util.Arrays;

public class AanagramString {
	public static boolean isAanagram(String s1,String s2) {
		if(s1.length()!=s2.length())
			return false;
		char [] ch1=s1.toCharArray();
		char [] ch2=s2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
//		if(Arrays.equals(ch1, ch2)) {
//			return true;
//		}
		
		for(int i=0;i<ch1.length;i++) {
			if(ch1[i]!=ch2[i])
				return false;
		}
		return true;
	}
	public static void main(String[] args) {
		System.out.println(isAanagram("listen", "silent"));
	}
}
