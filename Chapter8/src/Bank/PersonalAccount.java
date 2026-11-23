package Bank;

public class PersonalAccount extends Account
{
	private static final double MIN_BALANCE = 100.00;
	private static final double LOW_BALANCE_FEE = 2.00;

	public PersonalAccount(double bal, String fn, String ln, String street, String city, String province, String postalCode)
	{
		super(bal, fn, ln, street, city, province, postalCode);
	}

	public PersonalAccount(String ID)
	{
		super(ID);
	}

	public void withdrawal(double amt)
	{
		double previousBalance = getBalance();
		super.withdrawal(amt);

		if (getBalance() < previousBalance && getBalance() < MIN_BALANCE)
		{
			super.withdrawal(LOW_BALANCE_FEE);
		}
	}
}