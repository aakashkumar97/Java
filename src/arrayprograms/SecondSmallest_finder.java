package arrayprograms;

import java.util.Scanner;

public class SecondSmallest_finder {
	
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
		 int secondmin=0;
		 
		 for(int j=0;j<5;j++)
		 {
			 if(numbers[j]>secondmin)
			 {
				 secondmin=numbers[j];
			 }
		 }
		 
		 for(int k=0;k<5;k++)
		 {
			 if(numbers[k]<min)
			 {
				 secondmin=min;
				 min=numbers[k];
			 } else if (numbers[k]<secondmin && numbers[k]!=min) 
			 {
				 secondmin=numbers[k];
			 }
		 }
		 
		 System.out.println("Second smallest value is "+secondmin);
		 sc.close();
		 

	}
	
	
	public static void main(String[] args) {
		SecondSmallest_finder run=new SecondSmallest_finder();
		run.data();
		
	}

}
