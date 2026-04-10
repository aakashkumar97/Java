package arrayprograms;

import java.util.Scanner;

public class Smallest_finder {
	
	public void data()
	{
		Scanner sc = new Scanner(System.in);
		int[] numbers= new int[5];

		System.out.println("Enter 5 Numbers:");
		 for(int i=0;i<5;i++)
		 {
			 numbers[i]=sc.nextInt();
		 }
		 
		 int min=numbers[0];
		 
		 for(int j=0;j<5;j++)
		 {
			 if(numbers[j]<min)
			 {
				 min=numbers[j];
			 }
		 }
		 
		 System.out.println("Smallest value is "+min);
		 sc.close();
		 

	}
	
	public static void main(String[] args)
	{
		Smallest_finder run = new Smallest_finder();
		run.data();
		
	}
	
}