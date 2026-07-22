package com.languagefundamentals.scmethods01;
import java.util.Scanner;

public class ScannerMethodsdemo01 {
	
	void salarySlip(String employeName, double basicSalary) {
		double HRA = basicSalary*20/100;
		double DA = basicSalary*10/100;
		double GrossSalary = basicSalary+HRA+DA;
		System.out.println("Details of the Employeee");
		System.out.println("HRA(20%):" +HRA);
		System.out.println("DA(10%):" +DA);
		System.out.println("Gross Salary:" +GrossSalary);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Employee Name:");
		String employeName = sc.nextLine();
		
		System.out.println("Enter Basic Salary:");
		double basicSalary = sc.nextDouble();
		
		ScannerMethodsdemo01 s = new ScannerMethodsdemo01();
		s.salarySlip(employeName, basicSalary);
		
		sc.close();
	
	}

}
