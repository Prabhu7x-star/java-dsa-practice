package LCArray;

public class MedianOfSortedArray {

	public static void main(String[] args) {
		int n1[]= {1,2};
		int n2[]= {3,4};
		System.out.println(medianOfSortedArray(n1,n2));
	}

	public static double medianOfSortedArray(int[] n1, int[] n2) {
		int len=n1.length+n2.length;
		int[] mergeArray=new int[len];
		int i=0,j=0,k=0;
		double median;
		//merge two arrays
		while(i<n1.length && j<n2.length) {
			if(n1[i]<n2[j]) 
				mergeArray[k++]=n1[i++];
			else mergeArray[k++]=n2[j++];
		}
		//for remaining elements
		while(i<n1.length) mergeArray[k++]=n1[i++];
		while(j<n2.length) mergeArray[k++]=n2[j++];
		if(len%2==0)
			median=(mergeArray[len/2-1]+mergeArray[len/2])/2.0;
		else
			median=mergeArray[len/2];
		return median;
	}

}
