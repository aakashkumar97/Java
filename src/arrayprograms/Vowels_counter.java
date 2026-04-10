package arrayprograms;

import java.util.Scanner;

public class Vowels_counter {
	
	public void data()
	{
		Scanner sc = new Scanner(System.in);
		char[] alphabets= new char[5];
		int vowels = 0,consonants = 0;
		System.out.println("Enter 5 Alphabets:");
		 for(int i=0;i<5;i++)
		 {
			alphabets[i]=sc.next().charAt(0);
		 }
		 
		 for(int j=0;j<5;j++)
		 {
			 if (alphabets[j]=='a'||alphabets[j]=='e'||alphabets[j]=='i'||alphabets[j]=='o'||alphabets[j]=='u')
			 {
				 System.out.println(alphabets[j]+" is a vowel");
				 vowels++;
			 }
			 else
			 {
				 System.out.println(alphabets[j]+" is a consonant");
				 consonants++; 
			 }
			  
		 }
		 
		System.out.println("There is total " + vowels + " vowels and " + consonants + " consonants.");
		
		sc.close();
		
	}
	
	public static void main(String[] args)
	{
		Vowels_counter run = new Vowels_counter();
		run.data();
		
	}

}
