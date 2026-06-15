package Programming;

public class SumOfTwoElement {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8};
		System.out.println(isSumPossible(arr, 14));

	}
	static boolean isSumPossible(int[] arr,int key) {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==key) {
					System.out.println(arr[i]+" "+arr[j]);
					return true;
				}
			}
		}
		return false;
	}

}
