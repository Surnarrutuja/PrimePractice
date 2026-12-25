package com.constuctoroverloading;

public class ConstructorOverloading {
	
	public ConstructorOverloading() {
		System.out.println("Default Constructor");
	}
	
	public ConstructorOverloading(int i) {
		System.out.println("Constructor With INTEGER "+i);
	}
	
	public ConstructorOverloading(String str) {
		System.out.println("Constructor With String "+str);
	}
	
	public ConstructorOverloading(int i,String str) {
		System.out.println("Constructor With INTEGER and String "+i+" "+str);
	}
	
	public ConstructorOverloading(char ch) {
		System.out.println("Constructor With Character "+ch);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorOverloading c=new ConstructorOverloading();
		ConstructorOverloading c1=new ConstructorOverloading(12);
		ConstructorOverloading c2=new ConstructorOverloading("ABC");
		ConstructorOverloading c3=new ConstructorOverloading(15,"XYZ");
		ConstructorOverloading c4=new ConstructorOverloading('R');
		
	}

}
