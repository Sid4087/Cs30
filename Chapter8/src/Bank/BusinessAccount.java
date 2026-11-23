package Bank;

public class BusinessAccount extends Account
{
	private static final double MIN_BALANCE = 500.00;
	private static final double LOW_BALANCE_FEE = 10.00;

	public BusinessAccount(double bal, String fn, String ln, String street, String city, String province, String postalCode)
	{
		super(bal, fn, ln, street, city, province, postalCode);
	}

	public BusinessAccount(String ID)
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