package com.firstprojectnk;

//program for knowing the Address of the object and 


public class Laptop {
	
	@Override
	protected void finalize() {
		System.out.println("Object Destroyed");
	}

	public static void main(String[] args) {
		
		Laptop dell = new Laptop();
		System.out.println(dell);
		
		Laptop len = new Laptop();
		System.out.println(len);
		
		Laptop asu = new Laptop();
		System.out.println(asu);
		
		dell = null;
		len = null;
		
		System.gc();
		System.out.println("--------------------------");
		System.out.println(dell);
		System.out.println(len);
		System.out.println(asu);
	}

}
