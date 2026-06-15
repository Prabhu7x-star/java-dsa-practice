package Programming;

class BinarySearch 
{
	public static void main(String[] args) 
	{
		int[] a={1,2,3,4,5,6,7,8,9};
		System.out.println(search(a,6));
	}
    static int search(int[] a,int target){
		int start=0;
		int end=a.length-1;
		while(start<=end){
			int mid=(start+end)/2;
			if(a[mid]==target) return mid;
			else if(target>a[mid]) start=mid+1;
			else end=mid-1;
		}
		return -1;
	}
}