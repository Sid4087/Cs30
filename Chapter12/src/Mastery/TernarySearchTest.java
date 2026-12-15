package Mastery;

public class TernarySearchTest 
{

	public static void main(String[] args) 
	{
		int[] numbers = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
		int[] single = {42};
		int[] empty = {};

		System.out.println("Find 23: " + Searches.ternarySearch(numbers, 0, numbers.length - 1, 23));
		System.out.println("Find 2 first: " + Searches.ternarySearch(numbers, 0, numbers.length - 1, 2));
		System.out.println("Find 91 last: " + Searches.ternarySearch(numbers, 0, numbers.length - 1, 91));
		System.out.println("Find 15 missing: " + Searches.ternarySearch(numbers, 0, numbers.length - 1, 15));
		System.out.println("Find 42 single element: " + Searches.ternarySearch(single, 0, single.length - 1, 42));
		System.out.println("Find 10 in empty array: " + Searches.ternarySearch(empty, 0, empty.length - 1, 10));
	}
}
/*Screen Dump
Find 23: 5
Find 2 first: 0
Find 91 last: 9
Find 15 missing: -1
Find 42 single element: 0
Find 10 in empty array: -1
*/
