package collectionPrograms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CountSequence {

	public static void main(String[] args) {
		/*String pattern="ab";
		String matcher="mabcdabxyabc";
		Pattern p=Pattern.compile(pattern);
		Matcher m=p.matcher(matcher);
		int count=0;
		while(m.find()) {
			count++;
		}
		System.out.println(count);*/
		
		/*String pattern="[+]91[ ][6-9][0-9]{9}";
		String matcher="+91 9123456789";
		Pattern p=Pattern.compile(pattern);
		Matcher m=p.matcher(matcher);
		System.out.println(m.matches());*/
		
		String pattern="[a-z0-9]{4,}@gmail[.]com";
		String matcher="rockybhai69@gmail.com";
		Pattern p=Pattern.compile(pattern);
		Matcher m=p.matcher(matcher);
		System.out.println(m.matches());
	}

}
