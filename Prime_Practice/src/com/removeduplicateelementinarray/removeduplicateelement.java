package com.removeduplicateelementinarray;

public class removeduplicateelement {

	public static void main(String[] args) {
		
		int [] arr= {1,2,3,4,5,1,2,3};
		
		boolean isduplicate=false;
		
		System.out.println("After Remove Duplicate elements:");
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<i;j++) {
				
				if(arr[i]==arr[j]) {
					isduplicate=true;
					break;
				}
			}
				
				if(!isduplicate) {
					System.out.print(arr[i]+" ");
				}
				
			
		}

	}

}
