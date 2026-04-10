package arrayprograms;

import java.util.Scanner;

public class Reverse_int {
	
	public void run() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number to reverse");
		int input=sc.nextInt();
		int out=0;
		sc.close();
		
	
		for(;input>0;) {
			int a=input%10;
			out=out*10+a;
			input=input/10;
		}

		System.out.println(out);
			
	}
	
	public static void main(String[] args) {
		Reverse_int ob=new Reverse_int();
		ob.run();
	}
}