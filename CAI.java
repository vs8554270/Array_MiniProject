package mp_array;

import java.util.Scanner;

public class CAI 
{
	public static int[] cai(int size)
	{
		int[] arr = new int[size];
		// for intializing the array...
		Scanner sc = new Scanner(System.in);
		for(int i=0; i<size; i++)
		{
			System.out.println("Enter the "+i+"th element..");
			arr[i] = sc.nextInt();
		}
		return arr;
	}
	
	public static void printElem(int[] arr)
	{
		System.out.print("The array elements are : [");
		for(int i=0; i<arr.length; i++)
		{
			if(i==arr.length-1)
				System.out.print(arr[i]);
			else
				System.out.print(arr[i]+",");
		}
		System.out.println("]");
	}
}
