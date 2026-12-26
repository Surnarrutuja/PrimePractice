package com.findindex;

import java.util.Scanner;

public class findindexofelement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[] = {10,222,30,50};
		System.out.println("Original array:");
		for(int i=0;i<=arr.length-1;i++) {
			System.out.print(arr[i]+" ");	
		}
		System.out.println(" ");
		System.out.println("Enter a element: ");
		int ele=sc.nextInt();
		for(int i=0;i<=arr.length-1;i++) {
			if(ele==arr[i])	{
				System.out.println("Index of Element: "+i);
			}
		}
		
		
		

	}

}
