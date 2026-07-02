package com.firstprojectnk;

public class Test1 {
	
	static {
		System.out.println("Static block accesed");
		Test1 t1 = new Test1();
	}
	
	
	public static void main(String[] args) {
		System.out.println("Main method started");
		
	}
	
	{
		System.out.println("Instance block-1 accesesed");
	}
	
	{
		System.out.println("Instance block-2 accesesed");
	}
	
}
