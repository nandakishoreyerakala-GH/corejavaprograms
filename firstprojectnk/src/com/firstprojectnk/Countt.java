package com.firstprojectnk;

public class Countt {
	
	 static int var=0;
	
	{
//	System.out.println("hello");
	var++;
	}

	public static void main(String[] args) {
		Countt v= new Countt();
		Countt v1= new Countt();
		Countt v2= new Countt();
		Countt v3= new Countt();

		System.out.println(var);
	}

}
