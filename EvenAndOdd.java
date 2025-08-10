package mp_array;

public class EvenAndOdd 
{
	//PRINT EVEN ELEMENTS
	public static void printEvenElements(int[] arr)
	{
		for(int i=0; i<arr.length; i++)
		{
			int num = arr[i];
			if (num % 2==0)
				System.out.print(num + " ");
		}
	}
	
	//Sum of Even Elements
	public static int sumOfEven(int[] arr)
	{
		int sum =0;
		for(int i=0 ;i<arr.length ;i++)
		{
			int num = arr[i];
			if (num % 2==0)
				sum = sum + num;
		}
		return sum;
	}
	
	//Product of Even Elements
	public static int prodOfEven(int[] arr)
	{
		int prod =1;
		for(int i=0 ;i<arr.length ;i++)
		{
			int num = arr[i];
			if (num % 2==0)
				prod = prod*num;
		}
		return prod;
	}
	
	//PRINT ODD ELEMENTS
	public static void printOddElements(int[] arr)
	{
		for(int i=0; i<arr.length; i++)
		{
			int num = arr[i];
			if (num % 2!=0)
				System.out.print(num + " ");
		}
	}
	
	//Sum of Odd Elements
	public static int sumOfOdd(int[] arr)
	{
		int sum =0;
		for(int i=0 ;i<arr.length ;i++)
		{
			int num = arr[i];
			if (num % 2!=0)
				sum = sum + num;
		}
		return sum;
	}
	
	//Product of Even Elements
	public static int prodOfOdd(int[] arr)
	{
		int prod =1;
		for(int i=0 ;i<arr.length ;i++)
		{
			int num = arr[i];
			if (num % 2!=0)
				prod = prod*num;
		}
		return prod;
	}

}
