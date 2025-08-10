package mp_array;

public class SumAndProd 
{
	//SUM OF ARRAY ELEMENTS
	public static int sum(int[] arr)
	{
		int sum =0;
		for(int i=0 ;i<arr.length ;i++)
		{
			sum = sum+arr[i];
		}
		return sum;
	}

	//PRODUCT OF ARRAY ELEMENTS
	public static int prod(int[] arr)
	{
		int prod=1;
		for(int i=0 ;i<arr.length ;i++)
		{
			prod = prod*arr[i];
		}
		return prod;
	}
}
