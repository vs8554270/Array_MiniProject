package mp_array;

public class Rotation 
{
	//LEFT ROTATION
	public static int[] leftRotation(int[] arr, int n)
	{
		for (int i=n; i>0 ; i--)
		{
			int temp = arr[0];
			//fetching elem upto last before elem
			for(int j=0; j<arr.length -1 ; j++)
			{
				arr[j] = arr[j+1];
			}
			arr[arr.length-1] = temp;
		}
		return arr;
	}
	
	//RIGHT ROTATION
	public static int[] rightRotation(int[] arr, int n)
	{
		for (int i=n; i>0 ; i--)
		{
			int temp = arr[arr.length-1];
			//fetching elem upto last before elem
			for(int j=arr.length -1 ;j>0; j--)
			{
				arr[j] = arr[j-1];
			}
			arr[0] = temp;
		}
		return arr;
	}
}
