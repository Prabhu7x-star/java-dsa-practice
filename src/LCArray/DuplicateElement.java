package LCArray;

import java.util.HashSet;

public class DuplicateElement {
	public static int findDuplicate(int[] arr) {
		HashSet<Integer> seen=new HashSet<Integer>();
		for(int num:arr) {
			if(seen.contains(num)) {
				return num;
			}
			seen.add(num);
		}
		return -1;
	}
	public static void main(String[] args) {
		int[] arr= {1,3,4,5,6,7,5,4};
		System.out.println(findDuplicate(arr));
	}
}
