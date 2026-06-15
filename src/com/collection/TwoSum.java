package com.collection;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
	public static int[] twoSum(int[] arr,int target) {
		HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++) {
			int complement=target-arr[i];
			if(map.containsKey(complement)) {
				return new int[] {map.get(complement),i};//found
			}
			map.put(arr[i], i);//add current element
		}
		return new int[] {-1,-1};  //not found
	}
	public static void main(String[] args) {
		int[] arr= {1,3,5,7,9};
		int [] result=twoSum(arr,10);
		System.out.println(Arrays.toString(result));//[1,3]
	}
}
