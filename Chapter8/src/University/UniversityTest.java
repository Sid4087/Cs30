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