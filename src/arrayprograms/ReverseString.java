package arrayprograms;

import java.util.Scanner;

public class ReverseString {
	String out="";
	public void getReverse(String input)
	{
		
		// input="ramwati";
		char[] c = input.toCharArray();
		//c[]=r,a,m,w,a,t,i
		int size = c.length;
		for(int k=size-1;k>=0;k--)
		{
			out=out+c[k];
		}
		System.out.println(out)
;
	}

	public static void main(String[] args) {
		ReverseString ob = new ReverseString();
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the input");
		String input = sc.nextLine();
		ob.getReverse(input);
		sc.close();
	}

}