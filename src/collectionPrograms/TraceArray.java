package collectionPrograms;

public class TraceArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {2,4,5,7,3,9};
		System.out.println(traceArr(a,5));
		System.out.println(search(a,5,0));
	}
	static int traceArr(int[] a,int key) {
		if(a.length==0)throw new RuntimeException("Empty Array");
		for(int i=0;i<a.length;i++) {
			if(a[i]==key)
				return i;
		}
		return -1;
	}
	//Recursion
	static int search(int[]a,int key,int index) {
		if(index==a.length) return -1;
		if(a[index]==key) return index;
		return search(a,key,index+1);
	}
}
