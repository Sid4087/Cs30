/*

Program: VehicleTest.java          Last Date of this Revision: November,24,2026

Purpose: Implements an abstract Vehicle class with Car, Truck, and Minivan
         subclasses and tests their output in VehicleTest.

Author: Saeid Abdalla
School: CHHS
Course: CSE 3130 Object-Oriented Programming 2
 

*/
package Vehicles;

public class VehicleTest
{
	public static void main(String[] args)
	{
		Vehicle[] fleet = new Vehicle[3];
		fleet[0] = new Car(7.8, 5.9, 5, 425.0, 4, true);
		fleet[1] = new Truck(14.5, 10.8, 5, 1500.0, 4500.0, 1.8);
		fleet[2] = new Minivan(10.2, 7.6, 7, 920.0, 2, true);

		for (int i = 0; i < fleet.length; i++)
		{
			System.out.println(fleet[i]);
		}
	}
}
/* Screen Dump

Car City: 7.8 L/100km, Hwy: 5.9 L/100km, Seats: 5, Cargo: 425.0 L, Doors: 4, Sunroof: true
Truck City: 14.5 L/100km, Hwy: 10.8 L/100km, Seats: 5, Cargo: 1500.0 L, Towing: 4500.0 kg, Bed Length: 1.8 m
Minivan City: 10.2 L/100km, Hwy: 7.6 L/100km, Seats: 7, Cargo: 920.0 L, Sliding Doors: 2, Fold-Flat 3rd Row: true

*/