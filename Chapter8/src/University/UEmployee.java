package University;

public class UEmployee
{
	protected String name;
	protected double salary;

	public UEmployee(String n, double s)
	{
		name = n;
		salary = s;
	}

	public String getName()
	{
		return(name);
	}

	public double getSalary()
	{
		return(salary);
	}

	public String toString()
	{
		return("Name: " + name + ", Salary: $" + salary);
	}
}