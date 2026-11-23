/*

Program: Bank.java          Last Date of this Revision: November,23,2026

Purpose: Implements personal and business bank accounts extending Account,
         managing customer details, and applying low-balance withdrawal fees.

Author: Saeid Abdalla
School: CHHS
Course: CSE 3130 Object-Oriented Programming 2
 

*/
package Bank;

public class BankTest
{
	public static void main(String[] args)
	{
		PersonalAccount personal = new PersonalAccount(250.00, "Max", "Verstappen", "120 8 Ave SW", "Calgary", "AB", "T2P 1B3");

		System.out.println("Personal Account Created");
		System.out.println(personal + "\n");

		// Drops to $120.00 (still >= $100.00, no $2.00 fee)
		personal.withdrawal(130.00);
		System.out.println("After $130.00 withdrawal:");
		System.out.println(personal + "\n");

		// Drops to $90.00 (< $100.00), so $2.00 fee applies -> $88.00
		personal.withdrawal(30.00);
		System.out.println("After $30.00 withdrawal (with $2.00 low-balance fee):");
		System.out.println(personal + "\n");

		BusinessAccount business = new BusinessAccount(1000.00, "Aaron", "Donald", "400 3 St SW", "Calgary", "AB", "T2P 4H2");

		System.out.println("Business Account Created");
		System.out.println(business + "\n");

		// Drops to $450.00 (< $500.00), so $10.00 fee applies -> $440.00
		business.withdrawal(550.00);
		System.out.println("After $550.00 withdrawal (with $10.00 low-balance fee):");
		System.out.println(business + "\n");

		business.deposit(200.00);
		business.changeAddress("850 Centre St S", "Calgary", "AB", "T2G 2C5");
		System.out.println("After $200.00 deposit and address update:");
		System.out.println(business);
	}
}

/* Screen Dump

Personal Account Created
Max Verstappen
120 8 Ave SW
Calgary, AB  T2P 1B3
Current balance is $250.00

After $130.00 withdrawal:
Max Verstappen
120 8 Ave SW
Calgary, AB  T2P 1B3
Current balance is $120.00

After $30.00 withdrawal (with $2.00 low-balance fee):
Max Verstappen
120 8 Ave SW
Calgary, AB  T2P 1B3
Current balance is $88.00

Business Account Created
Aaron Donald
400 3 St SW
Calgary, AB  T2P 4H2
Current balance is $1,000.00

After $550.00 withdrawal (with $10.00 low-balance fee):
Aaron Donald
400 3 St SW
Calgary, AB  T2P 4H2
Current balance is $440.00Name:

After $200.00 deposit and address update:
Aaron Donald
850 Centre St S
Calgary, AB  T2G 2C5
Current balance is $640.00
*/