package com.bpi.Act3;


public class CarDetailsAndMaintenance {

	public static void main(String[] args) {
		
		Car car1 = new Car("Mitsubishi", "Montero Sport", 2019, 45000, 38000);
		Car car2 = new Car("Mazda", "Mazda CX 5", 2024, 8000, 5000);
		
		Car car3 = new Car();
			car3.setBrand("Toyota");
			car3.setModel("Alphard");
			car3.setYear(2020);
		
		System.out.println("\n ==== Car Info ====");
		car1.show(car1);
		car2.show(car2);
		System.out.println("This car is a " + car3.getBrand() + " " + car3.getModel() + ", purchased last " + car3.getYear() + ".");
		
		System.out.println("\n ==== Maintenance check ====");
		System.out.println(car1.checkMaintenance(car1));
		System.out.println(car2.checkMaintenance(car2));
		System.out.println(car3.checkMaintenance(car3));

		
	}
}
