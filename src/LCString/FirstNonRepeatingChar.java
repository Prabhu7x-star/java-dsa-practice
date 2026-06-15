package LCString;

import java.util.LinkedHashMap;

public class FirstNonRepeatingChar {
	public static char firstNonRepeat(String s) {
		LinkedHashMap<Character,Integer> map=new LinkedHashMap<Character, Integer>();
		char[] ch=s.toCharArray();
		for(char c:ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}
			else {
				map.put(c, 1);
			}
		}
		for(char c:ch) {
			if(map.get(c)==1) return c;
		}
		return '-';
	}
	public static void main(String[] args) {
		String s="aabcbde";
		System.out.println(firstNonRepeat(s));//output will be-c
	}
}
