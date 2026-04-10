package arrayprograms;

import java.util.Scanner;

public class ReverseStringConditional {
	
	public void run() {
		Scanner sc = new Scanner(System.in);
		String out="";
		boolean flag=false;
		
		System.out.println("Please enter the input");
		String input = sc.nextLine();
		System.out.println("Please enter another input");
		String input1 = sc.nextLine();
		
		String[] s = input.split(" ");
				
		for (int i=0;i<s.length;i++) {
			if(s[i].equals(input1)) {
				flag=true;
			}
		}
		
		if(flag==true) {
			for(int j=0;j<=s.length-1;j++) {
				char[] c = s[j].toCharArray();
				for(int k=c.length-1;k>=0;k--) {
					out=out+c[k];
				}
				out=out+" ";
			}		
		}
		
		else {
			char[] d=input1.toCharArray();
			for(int j=d.length-1;j>=0;j--) {
					out=out+d[j];
			}
		}
		System.out.println(out.trim());
		sc.close();
	}

	public static void main(String[] args) {
		ReverseStringConditional ob=new ReverseStringConditional();
		ob.run();
	}

}
