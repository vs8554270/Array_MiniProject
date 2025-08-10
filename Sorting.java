package mp_array;

public class Sorting 
{
	
	public static void swap(int[] arr, int i, int j)
	{
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
	
	//ASCENDING ORDER
	public static int[] ascendingOrder(int[] arr)
	{
		for(int i=0; i<arr.length ; i++)
		{
			for(int j=i+1; j<arr.length; j++)
			{
				int currentElem = arr[i];
				int nextElem = arr[j];
				if (currentElem > nextElem) 
				{
					swap(arr,i,j);
				}
			}
		}
		return arr;
	}
	
	//DESCENDING ORDER
	public static int[] descendingOrder(int[] arr)
	{
		for(int i=0; i<arr.length ; i++)
		{
			for(int j=i+1; j<arr.length; j++)
			{
				int currentElem = arr[i];
				int nextElem = arr[j];
				if (currentElem < nextElem) 
				{
					swap(arr,i,j);
				}
			}
		}
		return arr;
	}
}
