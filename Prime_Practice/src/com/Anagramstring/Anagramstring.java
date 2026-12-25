package com.Anagramstring;

public class Anagramstring {

	public static void main(String[] args) {
		String str="mam";
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);
		
		if(rev.equals(rev)) {
			System.out.println("Anagram string");
		}else {
			System.out.println("Not Anagram string");
		}

	}

}
