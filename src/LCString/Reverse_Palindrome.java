package LCString;

public class Reverse_Palindrome {
	public static String reverse(String s) {
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev+=s.charAt(i);
		}
		return rev;
	}
	public static boolean checkPalindrome(String s) {
		String s1=reverse(s);
		if(s.equals(s1))
			return true;
		return false;
	} 
	public static void main(String[] args) {
		String str="madam";
		System.out.println(reverse(str));
		System.out.println(checkPalindrome(str));
	}
}
