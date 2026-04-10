package arrayprograms;

import java.util.Scanner;

public class PrimeFinder {
	
	public void run() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers to find out which one is prime");
		int[] input=new int[5];
		
		for(int i=0;i<input.length;i++) {
			System.out.print("Enter no "+(i+1)+": ");
			input[i]=sc.nextInt();
		}
		System.out.println();
		
		
		for(int i=0;i<input.length;i++) {
		
		if(input[i]==0|input[i]==1)
		{
			System.out.println(input[i]+" is not a prime number.");
		}
		else
		{
			boolean flag=false;
			
			for(int j=2;j<input[i];j++)
			{
				if(input[i]%j==0)
				{
					System.out.println(input[i]+" is not a prime number.");
				flag=true;
				break;
				}
			}
			if(flag==false
					) {
				System.out.println(input[i]+" is a prime number.");
			}
			
		}
		}
		sc.close();
	}
	
	public static void main(String[] args) {
		PrimeFinder ob=new PrimeFinder();
		ob.run();
		
	}

}
