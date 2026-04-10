package arrayprograms;

import java.util.Scanner;

public class Largest_finder {
	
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
		 
		 for(int j=0;j<5;j++)
		 {
			 if(numbers[j]>max)
			 {
				 max=numbers[j];
			 }
		 }
		 
		 System.out.println("Largest value is "+max);
		 sc.close();
		 

	}
	
	public static void main(String[] args)
	{
		Largest_finder run = new Largest_finder();
		run.data();
		
	}
	
}
