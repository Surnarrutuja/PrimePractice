package com.separateevenoddelementfromarray;

public class evenoddelement {

	public static void main(String[] args) {
		int arr1[]= {23,45,78,12};
		
		System.out.println("Even Elements Are: ");
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]%2==0) {
				System.out.println(arr1[i]+" ");
			}
		}
		
		System.out.println("Odd Elements Are: ");
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]%2!=0) {
				System.out.println(arr1[i]+" ");
			}
		}

	}

}
