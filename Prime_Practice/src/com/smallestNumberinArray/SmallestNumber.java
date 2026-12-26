package com.smallestNumberinArray;

public class SmallestNumber {

	public static void main(String[] args) {
		int arr[] = {10,222,30,50};
		int min=arr[0];
		
		for(int i=0;i<=arr.length-1;i++) {
			if(min>arr[i]) {
				min=arr[i];
			}
		}
		
		System.out.println("smallest Number: "+min);

	}

}
