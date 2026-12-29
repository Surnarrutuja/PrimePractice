package com.findmaxdiffintwoarray;

public class maxdfifference {

	public static void main(String[] args) {
		int arr[]= {22,40,56,12};
		int arr1[]= {23,45,78,12};
		int max=arr[0];
		int max1=arr1[0];
		
		for(int i=0;i<arr.length-1;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
		}
		System.out.println("Max Number from 1st array: "+max);
		for(int j=0;j<arr1.length-1;j++) {
			if(max1<arr1[j]) {
				max1=arr1[j];
			}
		}
		System.out.println("Max Number from 2nd array: "+max1);
		
		int diff=0;
		
		if(max>max1) {
			diff=max-max1;
		}else {
			diff=max1-max;
		}
		
		
		System.out.println("Max Number Difference is: "+diff);

	}

}
