package LCArray;

import java.util.Arrays;

public class TwoPointer {
	public static boolean hasPairOfSum(int[] arr,int target) {
		int left=0;
		int right=arr.length-1;
		Arrays.sort(arr);
		while(left<right) {
			int sum=arr[left]+arr[right];
			if(sum==target) {
				System.out.println(arr[left]+" "+arr[right]);
				return true;
			}
			else if(sum<target) left++;
			else right--;
		}
		return false;
	}
	public static void main(String[] args) {
		int[] arr= {1,3,5,7,9,4};
		System.out.println(hasPairOfSum(arr, 14));
	}
}
