package Bank;

import java.text.NumberFormat;

public class Account
{
	private double balance;
	private Customer cust;
	private String acctID;

	public Account(double bal, String fName, String lName, String street, String city, String province, String postalCode)
	{
		balance = bal;
		cust = new Customer(fName, lName, street, city, province, postalCode);
		acctID = fName.substring(0, 1) + lName;
	}

	public Account(String ID)
	{
		balance = 0;
		cust = new Customer("", "", "", "", "", "");
		acctID = ID;
	}

	public String getID()
	{
		return(acctID);
	}

	public double getBalance()
	{
		return(balance);
	}

	public void deposit(double amt)
	{
		if (amt > 0)
		{
			balance += amt;
		}
	}

	public void withdrawal(double amt)
	{
		if (amt <= balance)
		{
			balance -= amt;
		}
		else
		{
			System.out.println("Not enough money in account.");
		}
	}

	public void changeAddress(String street, String city, String province, String postalCode)
	{
		cust.setAddress(street, city, province, postalCode);
	}

	public Customer getCustomer()
	{
		return(cust);
	}

	public boolean equals(Object acct)
	{
		if (this == acct)
		{
			return(true);
		}
		if (!(acct instanceof Account))
		{
			return(false);
		}
		Account testAcct = (Account)acct;
		return(acctID.equals(testAcct.acctID));
	}

	public String toString()
	{
		String accountString;
		NumberFormat money = NumberFormat.getCurrencyInstance();

		accountString = cust.toString();
		accountString += "Current balance is " + money.format(balance);
		return(accountString);
	}
}