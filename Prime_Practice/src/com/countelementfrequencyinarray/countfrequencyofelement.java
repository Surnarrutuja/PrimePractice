package com.countelementfrequencyinarray;

public class countfrequencyofelement {

	public static void main(String[] args) {
	
		int [] arr= {1,1,1,2,3,3,4};
	
	
	
		for(int i=0;i<arr.length;i++) {
			int count=1;	 
			boolean visited=false;		
			for(int j=0;j<i;j++) {			
				if(arr[i]==arr[j]) {				
					visited=true;				
					break;				
				}			
			}
		
			if(visited) {			
				continue;		
			}
		
			for(int k=i+1;k<arr.length;k++) {			
				if(arr[i]==arr[k]) {				
					count++;			
				}		
			}		
			System.out.println(arr[i]+"="+count);		
	
		}

	}

}
