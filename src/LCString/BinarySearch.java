package LCString;

public class BinarySearch {
	public static void main(String[] args) {
		int[] arr= {2,4,6,8,9,13,56};
		int target=13;
		int start=0;
		int end=arr.length-1;
		while(start<=end) {
			int mid=(start+end)/2;
			if(arr[mid]==target) {
				System.out.println(mid);
				break;
		}
			
			else if(arr[mid]<target) 
				start=mid+1;
			
			else
				end=mid-1;
		}
	}
}
