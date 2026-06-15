package Programming;

public class ReverseInteger {
	public static int reverse(int n) {
		int rev=0;
		while(n!=0) {
			int x=n%10;
			rev=(rev*10)+x;
			n/=10;
		}
		return rev;
	}
	public static void main(String[] args) {
		System.out.println(reverse(-123));
	}
}
