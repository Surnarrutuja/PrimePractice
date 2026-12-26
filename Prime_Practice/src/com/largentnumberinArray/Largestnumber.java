package com.largentnumberinArray;

public class Largestnumber {

	public static void main(String[] args) {
		int arr[] = {10,222,30,50};
		int max=arr[0];
		
		for(int i=0;i<=arr.length-1;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
		}
		
		System.out.println("Largest Number: "+max);
		

	}

}
