package Programming;


public class LeaderElement {

	public static void main(String[] args) {
		int[] arr= {17,18,5,4,6,1};
		int max = arr[arr.length - 1];
		System.out.print(max + " "); 

		for (int i = arr.length - 2; i >= 0; i--) {
		    if (arr[i] > max) {
		       max = arr[i];
		    System.out.print(max + " ");
		 }
	   }
	}
}

