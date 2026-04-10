package arrayprograms;

import java.util.Scanner;

public class Armstrong_num1 
{

	public int getcount(int num) {
		int count=0;
		for(;num>0;) {
			num=num/10;
			count++;
		}
		
		return count;
	}
	public void getArmstrong(int num) {
		
		int count = getcount(num);
		int temp=num;
		//153
		int out=0;
		for(;num>0;) {
			int a=num%10;
			num=num/10;
			int sum=1;
			for(int i=1;i<=count;i++) {
				sum=(sum*a);
			}
			out=out+sum;
		}
		if(temp==out) {
			System.out.println("Armtrong");
		}
		else {
			System.out.println("Not armstrong");
		}
	}
	
	public static void main(String[] args) {
		Armstrong_num1 ob = new Armstrong_num1();
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the input");
		int num = sc.nextInt();
		ob.getArmstrong(num);
		sc.close();
	}
}