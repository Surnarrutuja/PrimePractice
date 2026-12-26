package com.countoddnumber;

public class countodd {
	
	public static void main(String[] args) {
		int arr[] = {10,222,30,50,20,33,11,79,35};
		int count=0;
		for(int i=0;i<=arr.length-1;i++) {
			if(i%2!=0) {
				count++;
			}
		}
		System.out.println("Odd Number Count: "+count);
	}

}
