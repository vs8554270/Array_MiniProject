package mp_array;
import java.util.Scanner;
public class MainClass 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("----ARRAY PROGRAMMING ----");
		System.out.println("\nEnter the size of the array...");
		int size = sc.nextInt();
		int[] arr = CAI.cai(size);
		CAI.printElem(arr);
		boolean b = true;
		while(b) {
		System.out.println("Select type of operations");
		System.out.println("1.Sum And Product Of The Elements");
		System.out.println("2.Even And Odd Elements");
		System.out.println("3.Sorting Of Elements");
		System.out.println("4.Rotation Of Elements");
		System.out.println("5.Nth Largest & Nth smallest");
		System.out.println("6.Duplicate Elements");
		System.out.println("7.exit");
		int choice = sc.nextInt();
		int oper;
		switch(choice)
		{
			case 1:	System.out.println("Select 1 or 2");
					System.out.println("1.sum");
					System.out.println("2.product");
					oper = sc.nextInt();
					switch(oper)
					{
						case 1: System.out.println("The sum of the elements is:"+ SumAndProd.sum(arr));
								break;
						case 2: System.out.println("The product of the elements is:"+ SumAndProd.prod(arr));
								break;
						default: System.out.println("Invalid operation");
								 break;
					}
					break;
			
			case 2:	System.out.println("Select 1 or 2");
					System.out.println("1.even elements");
					System.out.println("2.odd elements");
					oper = sc.nextInt();
					switch(oper)
					{
						case 1: System.out.println("To print even elements, enter 1");
								System.out.println("To find sum of even elements, enter 2");
								System.out.println("To find product of even elements, enter 3");
								int op = sc.nextInt();
								switch(op)
								{
									case 1: EvenAndOdd.printEvenElements(arr);
											break;
									case 2: System.out.println("The sum of even elements is : "+ EvenAndOdd.sumOfEven(arr));
											break;
									case 3: System.out.println("The product of even elements is : "+ EvenAndOdd.prodOfEven(arr));
											break;
									default: System.out.println("Invalid operation");
									 		 break;
								}
								break;
						case 2: System.out.println("To print odd elements, enter 1");
								System.out.println("To find sum of odd elements, enter 2");
								System.out.println("To find product of odd elements, enter 3");
								op = sc.nextInt();
								switch(op)
								{
									case 1: EvenAndOdd.printOddElements(arr);
											break;
									case 2: System.out.println("The sum of even elements is : "+ EvenAndOdd.sumOfOdd(arr));
											break;
									case 3: System.out.println("The product of even elements is : "+ EvenAndOdd.prodOfOdd(arr));
											break;
									default: System.out.println("Invalid operation");
							 				 break;
								}
						default: System.out.println("Invalid operation");
								 break;
					}
					break;
			case 3: System.out.println("Select 1 or 2");
					System.out.println("1.Ascending Order");
					System.out.println("2.Descending Order");
					oper = sc.nextInt();
					switch(oper)
					{
						case 1: CAI.printElem(Sorting.ascendingOrder(arr));
								break;
						case 2: CAI.printElem(Sorting.descendingOrder(arr));
								break;
						default: System.out.println("Invalid option selected ....");
								 break;
					}
					break;
			case 4: System.out.println("Select 1 or 2");
					System.out.println("1.Left Rotation");
					System.out.println("2.Right Rotation");
					oper = sc.nextInt();		
					switch(oper)
					{
						case 1: CAI.printElem(Sorting.ascendingOrder(arr));
								break;
						case 2: CAI.printElem(Sorting.descendingOrder(arr));
								break;
						default: System.out.println("Invalid option selected ....");
				 		 		 break;
					}
					break;
			case 5: System.out.println("Enter n value");
					int n = sc.nextInt();
					System.out.println("Select 1 or 2");
					System.out.println("1.Nth largest ");
					System.out.println("2.Nth Smallest");
					oper = sc.nextInt();		
					switch(oper)
					{
						case 1: System.out.println("The nth largest element is : "+Nth_LargestAndSmallest.nthLargest(arr, n));
								break;
						case 2: System.out.println("The nth largest element is : "+Nth_LargestAndSmallest.nthLargest(arr, n));
								break;
						default: System.out.println("Invalid option selected ....");
				 		 		 break;
					}
					break;
			case 6: System.out.println("Select 1 for removing the duplicates..");
					System.out.println("Select 2 for printing the duplicates..");
					System.out.println("Select 3 for printing unique elements..");
					System.out.println("Select 4 for printing frequency of each element..");
					oper = sc.nextInt();			
					switch(oper)
					{
						case 1: System.out.print("After removing the duplicates : ");
								CAI.printElem(Duplicates.removeDup(arr));
								break;
						case 2: System.out.print("The duplicates are : ");
								Duplicates.printDupElem(arr);
								break;
						case 3 : System.out.print("The unique elements in the array are : ");
								 Duplicates.uniqueElem(arr);
								 break;
						case 4: System.out.println("The frequency of each element :");
								Duplicates.freqElem(arr);
								break;
						default: System.out.println("Invalid option selected ....");
						 		 break;
					}
					break;
			case 7: System.out.println("Thank You...");
					break;
			default: System.out.println("Invalid option selected ....\n please select options from 1 to 7...");
					 break;
			
			}
			System.out.println("Do u want to continue? [y/n]");
			String ch = sc.next().toLowerCase();
			if(!ch.equalsIgnoreCase("y"))
			{
				b = false;
			}
		}	
	}
}