package arrayprograms;

import java.util.Scanner;

public class SecondLargest_finder {
	
	public void data()
	{
		Scanner sc = new Scanner(System.in);
		int[] numbers= new int[5];

		System.out.println("Enter 5 Numbers:");
		 for(int i=0;i<5;i++)
		 {
			 numbers[i]=sc.nextInt();
		 }
		 
		 int max=0;
		 int secondmax=0;
		 
		 for(int j=0;j<5;j++)
		 {
			 if(numbers[j]>max)
			 {
				 secondmax=max;
				 max=numbers[j];
			 } else if (numbers[j]>secondmax && numbers[j]!=max) 
			 {
				 secondmax=numbers[j];
			 }
		 }
		 
		 System.out.println("Second Largest value is "+secondmax);
		 sc.close();
		 

	}
	
	public static void main(String[] args)
	{
		SecondLargest_finder run = new SecondLargest_finder();
		run.data();
		
	}
	
}