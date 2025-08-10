package mp_array;

public class Duplicates 
{
	//REMOVE DUPLICATES
	public static int[] removeDup(int[] arr)
	{
		int min = Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]!= min)
			{
				for(int j=i+1; j<arr.length-1; j++)
				{
					
					if(arr[i]==arr[j])
					{
						arr[j]=min;
					}
				}
			}
		}
		return arr;
	}
	
	//PRINTING DUPLICATES ELEMENTS
	public static void printDupElem(int[] arr)
	{
		int min = Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++)
		{
			int count=1;
			int cE = arr[i];
			if(cE != min)
			{
				for(int j=i+1; j<arr.length; j++)
				{
					int nE = arr[j];
					if(nE != min && cE==nE)
					{
						arr[j]=min;
						count++;
					}
				}
				if(count>1)
					System.out.println("The duplicate elems are "+cE);
			}
		}
	}
	
	//UNIQUE ELEMENTS
	public static void uniqueElem(int[] arr)
	{
		int min = Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++)
		{
			int count=1;
			int cE = arr[i];
			if(cE != min)
			{
				for(int j=i+1; j<arr.length; j++)
				{
					int nE = arr[j];
					if(nE != min && cE==nE)
					{
						arr[j]=min;
						count++;
					}
				}
				if(count==1)
					System.out.println(cE +" is the unique elems");
			}
		}
	}
	
	// FREQUENCY ELEMENTS
	public static void freqElem(int[] arr)
	{
		int min = Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++)
		{
			int count=1;
			int cE = arr[i];
			if(cE!= min)
			{
				for(int j=i+1; j<arr.length; j++)
				{
					int nE = arr[j];
					if(nE != min && cE == nE)
					{
						arr[j]=min;
						count++;
					}
				}
				System.out.println("The frequency of "+ cE+ " element = "+ count);
			}
		}
	}
}
