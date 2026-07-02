package com.firstprojectnk;

public class Student {
//	This is the Instance Data
	int Srollno;
	String Sname;
	int Sage;
	String Saddress;
	
	public static void main(String[] args) {
		System.out.println("---------------Student 1 Details------------------");
		
		Student s1 = new Student();
		 s1.Srollno = 617;
		 s1.Sname = "nandu";
		 s1.Sage = 21;
		 s1.Saddress = "SRPT";
		 
		System.out.println("Student Rollno:"+ s1.Srollno);
		System.out.println("Student Name:" + s1.Sname);	
		System.out.println("Student Percentage:" + s1.Sage);
		System.out.println("Student Address:" + s1.Saddress);
		
System.out.println("---------------Student 2 Details------------------");
		
		Student s2 = new Student();
		 s2.Srollno = 636;
		 s2.Sname = "Tharun";
		 s2.Sage = 21;
		 s2.Saddress = "KDD";
		 
		System.out.println("Student Rollno:"+ s2.Srollno);
		System.out.println("Student Name:" + s2.Sname);
		System.out.println("Student Percentage:" + s2.Sage);
		System.out.println("Student Address:" + s2.Saddress);
	}
}
