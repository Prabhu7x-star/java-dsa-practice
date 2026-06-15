package LCString;

public class LongestPalindromeSubString {

	public static void main(String[] args) {
		System.out.println(longestPalidromeSubString("babadbcbcb"));
	}
	public static String longestPalidromeSubString(String s) {
		String longest="";
		for(int i=0;i<s.length();i++) {
			for(int j=i;j<s.length();j++) {
				String sub=s.substring(i, j+1);
				if(isPalindrome(sub) && longest.length()<sub.length()) {
					longest=sub;
				}
			}
		}
		return longest;
	}
	public static boolean isPalindrome(String sub) {
		int left=0;
		int right=sub.length()-1;
		while(left<right) {
			if(sub.charAt(left)!=sub.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}
}
