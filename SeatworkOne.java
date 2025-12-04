package com.bpi.Seatwork1;


public class SeatworkOne {

	public static void main(String[] args) {
		Book bookOne = new Book();
		Tree myTree = new Tree();
		House myHouse = new House();
		
		bookOne.title = "Intro to Java";
		bookOne.author = "Juan DC";
		myTree.years = 100;
		myHouse.province = "Laguna";
		myHouse.country = "Philippines";
		
		bookOne.displayDetails();
		
		System.out.println(" ----");
		
		myTree.displayAge();
		
		System.out.println(" ----");
		
		myHouse.displayAddress();

	}
}
