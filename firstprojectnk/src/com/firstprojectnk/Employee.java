package com.firstprojectnk;

public class Employee {
	
	static String companyname = "VSS";
	static String location = "KPHB";
	
	int salary;
	String employename ;
	
	public static void main(String[] args) {
		
	}
	
	static {
		System.out.println("-------------Static block is accessed--------------");
		System.out.println("Name of the Company:" + companyname);
		System.out.println("Location of the Company:" + location);
		Employee v=  new Employee();
		
	}
	
	{
		System.out.println("--------Instance block is accessed----------");
		salary = 10000;
		employename  = "NK";
		System.out.println("Employe Salary:" + salary);
		System.out.println("Employe Name:" + employename);
		
	}

}
