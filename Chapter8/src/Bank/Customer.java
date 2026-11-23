package Bank;

import java.util.Scanner;

public class Customer
{
	private String firstName, lastName;
	private String street, city, province, postalCode;
	private Scanner input = new Scanner(System.in);

	public Customer(String fName, String lName, String street, String city, String province, String postalCode)
	{
		firstName = fName;
		lastName = lName;
		this.street = street;
		this.city = city;
		this.province = province;
		this.postalCode = postalCode;
	}

	public void setAddress(String street, String city, String province, String postalCode)
	{
		this.street = street;
		this.city = city;
		this.province = province;
		this.postalCode = postalCode;
	}

	public void changeStreet()
	{
		System.out.print("Enter street: ");
		street = input.nextLine();
	}

	public void changeCity()
	{
		System.out.print("Enter city: ");
		city = input.nextLine();
	}

	public void changeProvince()
	{
		System.out.print("Enter province: ");
		province = input.nextLine();
	}

	public void changePostalCode()
	{
		System.out.print("Enter postal code: ");
		postalCode = input.nextLine();
	}
	
	public String toString()
	{
		String custString;

		custString = firstName + " " + lastName + "\n";
		custString += street + "\n";
		custString += city + ", " + province + "  " + postalCode + "\n";
		return(custString);
	}
}