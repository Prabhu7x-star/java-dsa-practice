package LCString;
public class ShortestPalindrome {

    public static void main(String[] args) {
        System.out.println(shortestPalindrome("aacecaaa")); // aaacecaaa
        System.out.println(shortestPalindrome("abcd"));     // dcbabcd
    }

    static String shortestPalindrome(String s) {

        int end = s.length();

        // find longest palindrome starting from index 0
        while (end > 0) {
            if (isPalindrome(s, 0, end - 1)) {
                break;
            }
            end--;
        }

        // remaining part (NOT palindrome)
        String remaining = s.substring(end);
        // reverse remaining and add in front
        return reverse(remaining) + s;
    }

    static boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    static String reverse(String s) {
        String r = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            r += s.charAt(i);
        }
        return r;
    }
}
