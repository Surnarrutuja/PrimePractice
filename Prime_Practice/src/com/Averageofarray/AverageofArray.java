package com.Averageofarray;

public class AverageofArray {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40};
		int sum=arr[0];
		
		for(int i=0;i<=arr.length-1;i++) {
			sum=sum+arr[i];	
		}
		double avg=sum/arr.length;
		System.out.println("Sum of Array: "+sum);
		System.out.println("Average: "+avg);

	}

}
