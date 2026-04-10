package arrayprograms;

import java.util.Scanner;

public class CharCount {
	
	public void run() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please Enter a Name: ");
		String name = sc.next();
		char[] c=name.toUpperCase().toCharArray();
		int[]count = new int[c.length];
		
		for(int i=0;i<c.length;i++) {
			for( int j=0;j<c.length;j++) {
				if(c[i]==c[j]) {
					count[i]++;	
				} 	
			}
			System.out.println(c[i]+" = " +count[i]);	
		}
		sc.close();
		}
	
	public static void main(String[] args) {
		CharCount ob=new CharCount();
		ob.run();
	}

}