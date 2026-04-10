package collectionProgram;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListCompare {
	
	public void getCompare(ArrayList<String> list1, ArrayList<String> list2) {

		try {
			for(String data:list1) {
				
				for(String data1:list2) {
						System.out.println(data.equals(data1));
						list2.remove(0);
						break;
				}
			}	
		} 
		
		catch (Exception e) {
			System.out.println("Error in get compare"+e);
		}
	}
	
	public static void main(String[] args) {
		ArrayListCompare ob = new ArrayListCompare();
		
		ArrayList<String> li0= new ArrayList<String>();
		ArrayList<String> li1= new ArrayList<String>();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter data for the first Array List");
		for(int i=0;i<5;i++) {
			li0.add(sc.next());
		}
		
		System.out.println("Enter data for the Second Array List");
		for(int i=0;i<5;i++) {
			li1.add(sc.next());
		}
		ob.getCompare(li0,li1);
		sc.close();
	}
}
