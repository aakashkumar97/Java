package arrayprograms;

import java.util.Scanner;

public class Prime_number_demo 
{

	public void getPrime(int input)
	{
		if(input==0|input==1)
		{
			System.out.println(input+" is not prime");
		}
		else
		{
			boolean flag=false;
			
			for(int i=2;i<input;i++)
			{
				if(input%i==0)
				{
					System.out.println(input+" is not prime");
				flag=true;
				break;
				}
			}
			if(flag==false
					) {
				System.out.println(input+" is prime");
			}
			
			
		}

	}
	
	public static void main(String[] args)
	{
		Prime_number_demo ob = new Prime_number_demo();
		Scanner sc = new Scanner(System.in);
		System.out.println("Plese enter the num");
		int num = sc.nextInt();
		ob.getPrime(num);
		sc.close();
	}
}