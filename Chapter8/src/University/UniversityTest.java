/*

Program: UniverstiyTest.java          Last Date of this Revision: November,24,2026

Purpose: Implements a university employee hierarchy with UEmployee, Faculty,
         and Staff classes and tests their output in UniversityTest.

Author: Saeid Abdalla
School: CHHS
Course: CSE 3130 Object-Oriented Programming 2
 

*/
package University;

public class UniversityTest
{
	public static void main(String[] args)
	{
		UEmployee emp = new UEmployee("Alex Taylor", 55000);
		Faculty prof = new Faculty("Bill James", 85000, "Computer Science");
		Staff clerk = new Staff("Jane Doe", 45000, "Administrative Assistant");

		System.out.println(emp + "");
		System.out.println(prof + "");
		System.out.println(clerk);
	}
}
/* Screen Dump
Name: Alex Taylor, Salary: $55000.0
Name: Bill James, Salary: $85000.0, Department: Computer Science
Name: Jane Doe, Salary: $45000.0, Job Title: Administrative Assistant
*/