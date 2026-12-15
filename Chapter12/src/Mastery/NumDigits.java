package Mastery;

public class NumDigits
{
	public static int numDigits(int n)
	{
		if (n > -10 && n < 10)
		{
			return 1;
		}
		else
		{
			return 1 + numDigits(n / 10);
		}
	}

	public static void main(String[] args)
	{
		System.out.println("0 - " + numDigits(0) + " digit(s)");      
		System.out.println("7 - " + numDigits(7) + " digit(s)");         
		System.out.println("-9 - " + numDigits(-9) + " digit(s)");       
		System.out.println("42 - " + numDigits(42) + " digit(s)");       
		System.out.println("-85 - " + numDigits(-85) + " digit(s)");     
		System.out.println("12345 - " + numDigits(12345) + " digit(s)"); 
		System.out.println("-9876 - " + numDigits(-9876) + " digit(s)"); 
	}
}
/*Screen Dumps

0 - 1 digit(s)
7 - 1 digit(s)
-9 - 1 digit(s)
42 - 2 digit(s)
-85 - 2 digit(s)
12345 - 5 digit(s)
-9876 - 4 digit(s)
*/