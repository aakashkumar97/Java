package tests;

import java.util.Scanner;

public class UniqueValueArray {
	Scanner sc = new Scanner(System.in);
	
	public void storeAndPrint() {
		System.out.println("Enter the Data to store in array");
		int[] input=new int[5];
		
		for (int i=0;i<5;i++) {
			input[i]=sc.nextInt();
			for(int j=0;j<i;j++) {
				if(input[i]==input[j]) {
					System.out.println("Duplicate");
					i--;
				}
			}	
		}
		for(int out:input) {
			System.out.println(out);
		}
	}
	
	public static void main(String[] args) {
		UniqueValueArray ob = new UniqueValueArray();
		System.out.println("Program to store unique data in array");
		ob.storeAndPrint();
	}

}
