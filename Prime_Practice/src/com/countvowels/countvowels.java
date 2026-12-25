package com.countvowels;

public class countvowels {

	public static void main(String[] args) {
		String str="Rutuja";
		int count=0;
		String str1=str.toUpperCase();
		for(int i=0;i<=str1.length()-1;i++) {
			char ch=str1.charAt(i);
			if(ch== 'A' || ch=='E' || ch=='I' || ch=='O' ||
					ch=='U') {
				count++;
			}
			
		}
		System.out.println(count);

	}

}
