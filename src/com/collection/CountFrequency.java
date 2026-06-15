package com.collection;

import java.util.HashMap;

public class CountFrequency {
	public static void findMaxFrequency(int[] arr) {
		HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++) {
			if(map.containsKey(arr[i])) {
				int oldcount=map.get(arr[i]);
				map.put(arr[i], oldcount+1);
			}
			else {
				map.put(arr[i], 1);
			}
		}
		int maxcount=0;
		int result=-1;
		for(int key:map.keySet()) {
			int count=map.get(key);
			if(count>maxcount) {
				maxcount=count;
				result=key;
			}
		}
		System.out.println(result+"--->"+maxcount);
	}
	public static void main(String[] args) {
		int[] arr= {1,3,5,6,4,5,4,3,2,3,6,3};
		findMaxFrequency(arr);
	}
}
