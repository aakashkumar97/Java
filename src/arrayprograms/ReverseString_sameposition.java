package arrayprograms;

import java.util.Scanner;

public class ReverseString_sameposition 
{

	public void getreverse(String input)
	{
		String out="";
		// input="my name is raja";
		String[] s = input.split(" ");
		//s[0]=my, s[1]=name, s[2]=is, s[3]=raja
		for(int i=0;i<=s.length-1;i++) //outer
		{
			char[] c = s[i].toCharArray();
			for(int k=c.length-1;k>=0;k--) //inner
			{
				out=out+c[k];
			}
			out=out+" ";
		}
		System.out.println(out.trim());
		
	}
	
	public static void main(String[] args) {
		ReverseString_sameposition ob = new ReverseString_sameposition();
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the input");
		String data = sc.nextLine();
		ob.getreverse(data);
		sc.close();
	}
}