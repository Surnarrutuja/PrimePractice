package com.sumofevenodd;

public class sumevenodd {

	public static void main(String[] args) {
		int arr[] = {10,222,30,50,20,33,11,79,35};
		int even=0;
		int odd=0;
		for(int i=0;i<=arr.length-1;i++) {
			if(i%2==0) {
				even=even+arr[i];
			}else {
				odd=odd+arr[i];
			}
		}
		System.out.println("Sum Even Number: "+even);
		System.out.println("Sum Odd Number: "+odd);

	}

}
