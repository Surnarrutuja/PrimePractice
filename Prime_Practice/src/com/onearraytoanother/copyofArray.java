package com.onearraytoanother;

public class copyofArray {

	public static void main(String[] args) {
		int arr[] = {10,222,30,50};
		int arr1[]=new int[arr.length];
		System.out.println("Original array:");
		for(int i=0;i<=arr.length-1;i++) {
			arr1[i]=arr[i];
			System.out.print(arr[i]+" ");
			
		}
		System.out.println(" ");
		System.out.println("Copy of array:");
		for(int i=0;i<=arr1.length-1;i++) {
			System.out.print(arr1[i]+" ");
		}

	}

}
