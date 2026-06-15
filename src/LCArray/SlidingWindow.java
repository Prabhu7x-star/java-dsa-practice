package LCArray;

public class SlidingWindow {
	public static int maxSum(int[] arr,int k) {
		int windowsum=0;
		for(int i=0;i<k;i++)
			windowsum+=arr[i];
		int maxsum=windowsum;
		for(int i=k;i<arr.length;i++) {
			windowsum=windowsum+arr[i]-arr[i-k];
			maxsum=Math.max(maxsum, windowsum);
		}
		return maxsum ;
	}
	public static void main(String[] args) {
		int[] arr= {1,3,4,6,8};
		System.out.println(maxSum(arr, 2));
	}
}
