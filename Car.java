package com.Initialization;

public class Car {
	static int cc=1000; //global Variable
	int price=200; //Global non static variable
	
	Car(){
		int speed=400;//Local variable
		System.out.println("Speed:"+speed);
		System.out.println("cc:"+ Car.cc);
		System.out.println("price:"+price);
	}
	public static void main(String[] args) {
		Car c1=new Car();
	}

}
