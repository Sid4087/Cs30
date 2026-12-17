package Mastery;

public class TernarySearchTest 
{

	public static void main(String[] args) 
	{
		int[] numbers = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

		System.out.println("Find 23: " + Searches.ternarySearch(numbers, 0, numbers.length - 1, 23));
		System.out.println("Find 2 first: " + Searches.ternarySearch(numbers, 0, numbers.length - 1, 2));
		System.out.println("Find 91 last: " + Searches.ternarySearch(numbers, 0, numbers.length - 1, 91));
	}
}
/*Screen Dump
Find 23: 5
Find 2 first: 0
Find 91 last: 9

*/
