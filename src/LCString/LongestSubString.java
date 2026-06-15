package LCString;

public class LongestSubString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(lengthOfLongestSubstring("abcabdbca"));

	}
	  public static int lengthOfLongestSubstring(String s) {
	        int max=Integer.MIN_VALUE;
	        for(int i=0;i<s.length();i++) {
	        	String sub="";
	        	for(int j=i;j<s.length();j++) {
	        		if(isRepeated(sub, s.charAt(j)))
	        			break;
	        		sub+=s.charAt(j);	        	
	        	}
	        	if(sub.length()>max)
	        		max=sub.length();
	        }
	        
	        
	        return max;
	    }
	  static boolean isRepeated(String sub,char ch) {
		  for(int i=0;i<sub.length();i++) {
			  if(sub.charAt(i)==ch)
				  return true;
		  }
		  return false;
	  }

}
