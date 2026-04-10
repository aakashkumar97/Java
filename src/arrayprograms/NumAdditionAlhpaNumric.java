package arrayprograms;

import java.util.Scanner;

public class NumAdditionAlhpaNumric {
	
	public void addNumeric(String input) {
		char[] c=input.toCharArray();
		int sum=0;
		for(int i=0;i<c.length;i++) {
			if(Character.isDigit(c[i])) {
				 sum=sum+(Character.getNumericValue(c[i]));	
			}
		}
		System.out.println("addition of the numeric values is "+ sum);
	}
	

	public static void main(String[] args) {
		NumAdditionAlhpaNumric ob=new NumAdditionAlhpaNumric();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any Alphanumeric Input: ");
		String input=sc.next();
		ob.addNumeric(input);
		sc.close();
	}

}
