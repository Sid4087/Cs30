package Mastery;

public class Searches
{
	public static int binarySearch(int[] items, int start, int end, int goal) 
	{
		if (start > end) 
		{
			return(-1);
		} 
		else 
		{
			int mid = (start + end) / 2;
			if (goal == items[mid]) 
			{
				return(mid);
			} 
			else if (goal < items[mid]) 
			{
				return(binarySearch(items, start, mid-1, goal));
			} 
			else 
			{
				return(binarySearch(items, mid+1, end, goal));
			}
		}
	}

	public static int ternarySearch(int[] items, int start, int end, int goal) 
	{
		if (items == null || start > end || start < 0 || end >= items.length) 
		{
			return(-1);
		} 
		else 
		{
			int range = end - start;
			int point1 = start + (end - start) / 3;
			int point2 = start + 2 * (end - start) / 3;

			if (goal == items[point1]) 
			{
				return(point1);
			} 
			else if (goal < items[point1]) 
			{
				return(ternarySearch(items, start, point1 - 1, goal));
			} 
			else if (goal == items[point2]) 
			{
				return(point2);
			} 
			else if (goal < items[point2]) 
			{
				return(ternarySearch(items, point1 + 1, point2 - 1, goal));
			} 
			else 
			{
				return(ternarySearch(items, point2 + 1, end, goal));
			}
		}
	}
}