package mp_array;

public class Nth_LargestAndSmallest 
{
	public static int nthLargest(int [] arr, int n)
	{
		int nthLargest=0;
		while(n>0)
		{
			int largest = Integer.MIN_VALUE;
			int index =-1;
			for(int i=0;i<arr.length;i++)
			{
				int currentElem = arr[i];
				if(currentElem>largest)
				{
					largest = arr[i];
					index =i;
				}
			}
			nthLargest = largest;
			arr[index] =Integer.MIN_VALUE;
			n--;
		}
		return nthLargest;
	}
	
	public static int nthSmallest(int [] arr, int n)
	{
		int nthSmallest=0;
		while(n>0)
		{
			int smallest = Integer.MAX_VALUE;
			int index = 0;
			for(int i=1;i<arr.length;i++)
			{
				int currentElem = arr[i];
				if(currentElem<smallest)
				{
					smallest = currentElem;
					index =i;
				}
				arr[index] =Integer.MAX_VALUE;
			}
			nthSmallest = smallest;
			n--;
		}
		return nthSmallest;
	}
	
	public static void main(String[] args) {
		int[] arr = new int[3];
		arr[0] = 12;
		arr[1] = 98;
		arr[2] = 45;
		int n =1;
		System.out.println("nth largest = " + nthLargest(arr, n));
		System.out.println("nth smallest = " + nthSmallest(arr, n));
	}
}
