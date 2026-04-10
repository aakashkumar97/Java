package arrayprograms;

import java.util.Scanner;

public class CharacterFinder {
	
	public void run() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please Enter a Name: ");
		String name = sc.next();
		System.out.print("Please Enter a Character to find its occurrence: ");
		char inC = sc.next().charAt(0);
		char[] c=name.toLowerCase().toCharArray();
		int count=0;
		for(int i=0;i<c.length;i++) {
			
			if(c[i]==inC) {
				count++;
			}
		}
		 
		System.out.println("Occurrence of the letter "+inC+" in word "+name+" is "+count+" times.");
		
		sc.close();
	}
	
	public static void main(String[] args) {
		CharacterFinder ob = new CharacterFinder();
		ob.run();
		
	}

}