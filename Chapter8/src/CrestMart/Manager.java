package CrestMart;

public class Manager extends Employee
{
	private double yearlySalary;
	
	//Constructor Method
	public Manager(String fr, String ls, double S)
	{
		super(fr,ls);

		yearlySalary = S;
		
	}
	
	public double pay(double weeks)
	{
		double payEarned;
		
		payEarned = yearlySalary/52 * weeks;
		
		return payEarned;
	}
	
	public String toString() 
	{
		return(super.toString() + ", Manager Salary: " + yearlySalary);
	}
}
