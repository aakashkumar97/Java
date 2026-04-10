package arrayprograms;

import java.util.Scanner;

public class OddEvenFinder {
	public void run() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers to find odd and even numbers between them");
		int[] input=new int[2];
		
		for(int i=0;i<input.length;i++) {
			System.out.print("Enter no "+(i+1)+": ");
			input[i]=sc.nextInt();
		}
		System.out.println();
		for(int j=input[0]+1;j<(input[input.length-1]);j++) {
			
			if(j%2==0) {
				System.out.println(j+" is an even number");
			}
			else {
				System.out.println(j+" is an odd number");
			}
			
		}
		sc.close();
		
	}
	
	public static void main(String[] args) {
		OddEvenFinder ob=new OddEvenFinder();
		ob.run();
		
	}

}
