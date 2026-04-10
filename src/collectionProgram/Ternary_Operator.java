package collectionProgram;

public class Ternary_Operator {
	
	public static void main(String[] args) {
		int marks = 4;
		
//		System.out.println((marks>=33)? "Pass" : "Fail");
		
		switch (marks) {
		case 1 -> System.out.println("One");
			
		case 2 -> System.out.println("Two"); 
			
		case 3 -> System.out.println("Three");
			
		case 4 -> System.out.println("Four");
			
		case 5 -> System.out.println("Five");
		
		default -> System.out.println("Error");
		
		}
		
	}

}
