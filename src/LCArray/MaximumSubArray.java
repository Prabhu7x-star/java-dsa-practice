package LCArray;

public class MaximumSubArray {
	public static int maxSubArray(int[] arr) {
		int currentsum=arr[0];
		int maxsum=arr[0];
		for(int i=1;i<arr.length;i++) {
			currentsum=Math.max(arr[i], arr[i]+currentsum);
			maxsum=Math.max(currentsum, maxsum);
		}
		return maxsum;
	}
	public static void main(String[] args) {
		int[] arr= {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		System.out.println(maxSubArray(arr));
	}
}
