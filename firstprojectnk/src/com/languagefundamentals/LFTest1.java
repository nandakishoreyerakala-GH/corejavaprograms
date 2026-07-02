package com.languagefundamentals;

public class LFTest1 {
	int a = 10;
	String S= "Nk";
	
	public static void main(String[] args) {
		System.out.println("Main Method Started");
		LFTest1 N = new LFTest1();
		N.a = 20;
		N.S = "NM";
		
		System.out.println(N.a);
		System.out.println(N.S);
		
		LFTest1 M = new LFTest1();
		System.out.println(M.a);
		System.out.println(M.S);
		
		System.out.println("Main Method Ended");
		
		
	}

}
