package com.sumevenoddelement;

public class sumevenodd {

	public static void main(String[] args) {

		int arr1[]= {23,45,78,12};
		
		int sumeven=0;
		int sumodd=0;

		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]%2==0) {
				sumeven=sumeven+arr1[i];
			}
		}
		System.out.println("sum of even element: "+sumeven);
		
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]%2!=0) {
				sumodd=sumodd+arr1[i];
			}
		}
		
		System.out.println("sum of odd element: "+sumodd);
	}

}
