package arrayprograms;

import java.util.Scanner;

public class Armstrong_num 
{

	public void getArmstrong(int num)
	{
		int temp=num;
		//153
		int sum=0;
		for(;num>0;)

		{
			int a=num%10;
			num=num/10;
			sum=sum+(a*a*a);
		}
		if(temp==sum)
		{
			System.out.println("Armtrong");
		}
		else
		{
			System.out.println("Not armstrong");
		}
	}
	
	public static void main(String[] args) {
		Armstrong_num ob = new Armstrong_num();
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the input");
		int num = sc.nextInt();
		ob.getArmstrong(num);
		sc.close();
	}
}