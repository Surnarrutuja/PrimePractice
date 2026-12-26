package com.differencelargestsmallest;

public class Differencelargestsmallest {

	public static void main(String[] args) {
		int arr[] = {10,222,30,50};
		int min=arr[0];
		int max=arr[0];
		for(int i=0;i<=arr.length-1;i++) {
			if(min>arr[i]) {
				min=arr[i];
			}
		}
		
		System.out.println("smallest Number: "+min);
		
		for(int i=0;i<=arr.length-1;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
		}
		
		System.out.println("largest Number: "+max);
		
		int difference=max-min;
		
		System.out.println("Difference: "+difference);

	}

}
