package com.languagefundamentals.Constructors;

public class Car {
	int carNo;
	String carName;
	
	Car(int carNo, String carName){
		this.carNo=carNo;
		this.carName=carName;
	}

	public static void main(String[] args) {
		System.out.println("Details Of the Cars");
		
		Car c1 = new Car(01, "MG");
		c1.show();
	}
	
	void show() {
		System.out.println("Car Number:" + carNo);
		System.out.println("Car Nname:" + carName);
	}
}
