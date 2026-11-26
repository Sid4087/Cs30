package Skillbuidlers;

import java.util.Random;
import java.util.Scanner;

public class ObjectsMergeSort 
{
	public static void ArrayList(String[] array)
	 {
		for(int i = 0; i < array.length, i++)
		{
			System.out.println(array[i]);
		}
		System.out.println("/n");
		
		public static void sortObjectArray()
		{
		 Scanner input = new Scanner(System.in);
		 int numItems;
		 int[] test;
		 Random rand = new Random();

		 System.out.print("Enter number of elements: ");
		 numItems = input.nextInt();

		 /* populate array with random integers */
		
		 for(int i=0; i < NUMOBJECTS; i++)
			{
				doubleArray.add(new Double(Math.random()));
			}
			System.out.println("Unsorted: ");
			displayArray(test);
			
			Sorts.mergeSort(test);
			
			System.out.println("Sorted: ");
			displayArray(test);
		 
		 
	
		 Sorts.selectionSort(doubleArray);
	
	}
	public static void main(String[] args) 
	{
		sortObjectArray();

	}

}
