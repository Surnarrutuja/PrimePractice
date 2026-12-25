package com.uppercaselowercase;

public class uppercaselowercase {

	public static void main(String[] args) {
		String str="Rutuja";
		int count1=0;
		int count2=0;
		for(int i=0;i<=str.length()-1;i++) {
			char ch=str.charAt(i);
			if(Character.isUpperCase(ch)) {
				count1++;
			}else {
				count2++;
			}
			
			
		}
		System.out.println("uppercase: "+count1);
		System.out.println("lowercase: "+count2);

	}

}
