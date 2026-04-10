package tests;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class VotingUtility {
	public VotingUtility() {
		exceltolist();
	}
	
    Scanner sc = new Scanner(System.in);
    String name ="", fname="", idType="", idNo="";
    int age=0, partyNo=0;
    boolean flag=false;
	String path="C:\\Users\\Aakash\\Documents\\eclipse-workspace\\Aakash Kumar\\TestData\\Testdata.xlsx";
	ArrayList<String> aadhaar = new ArrayList<String>();
	ArrayList<String> voter = new ArrayList<String>();
    
    public String getReaddata(String path,int sheetno, int colno, int rowno) {
		String value="";
		try {
			FileInputStream fis = new FileInputStream(path);
			XSSFWorkbook wb= new XSSFWorkbook(fis);
			XSSFSheet sheet = wb.getSheetAt(sheetno);
			value=sheet.getRow(rowno).getCell(colno).getStringCellValue();
			wb.close();
		} catch (Exception e) {
			System.out.println("Issue in getReaddata "+e);
		}
		return value;
	}
    
    
	public void exceltolist() {
		try {
			for(int i=0;i<=50;i++) {
				aadhaar.add(getReaddata(path,0,1,i));
				voter.add(getReaddata(path,0,2,i));
			}	
		} catch (Exception e) {
			System.out.println("Issue in excel to Arraylist Copy"+e);
		}
	}
	
	
	public void basicDetails() {
		try {
	        System.out.println("---------- Voting Utility ----------");
	        System.out.println();
	        System.out.print("Enter your Name: ");
	        name = sc.nextLine();

	        System.out.print("Enter your Father's Name: ");
	        fname = sc.nextLine();
	        
	        System.out.print("Enter your Age: ");
	        age = sc.nextInt();
	        sc.nextLine();
	        ageValidate();
			
		} catch (Exception e) {
			System.out.println("Issue in Basic Details "+e);
		}    
	}
	
	
	public void ageValidate() {	
		try {
			if (age >= 18) {
	            chooseID();
	        } else {
	        	
	        	throw new Exception("Sorry! you are not eligible to vote.");
	        }
		} catch (Exception e) {
			System.out.println(e);
			main(null);
		}
	}
	
	
	public void chooseID() {
		try {
	        System.out.println("Choose an ID to Proceed.");
	        System.out.println("Press 1 for Aadhaar");
	        System.out.println("Press 2 for Voter ID");
	        int idOpt = sc.nextInt();
	        sc.nextLine();
	        switch (idOpt) {
	            case 1 -> validate("Aadhaar", aadhaar);
	            case 2 -> validate("Voter ID", voter);
	            default -> throw new Exception("You chose an incorrect option, Try again");
	        }
		} catch (Exception e) {
			System.out.println(e);
			main(null);
		}
	}
	
	
    public void validate(String id, ArrayList<String> arraylist) {
    	try {
    		idType=id;
            System.out.print("Enter your "+idType+" number: ");
            idNo = sc.next();
            sc.nextLine();
            if(arraylist.contains(idNo.toUpperCase())) {
            	chooseCandidate();
            }
            else {
				throw new Exception("Record not found!");
			}
			
		} catch (Exception e) {
			System.out.println(e);
			main(null);
		}
    }
    
    
    public void chooseCandidate() {
    	try {
    		System.out.println("Choose party to vote:");
            System.out.println("Press 1 for Congress");
            System.out.println("Press 2 for BJP");
            System.out.println("Press 3 for AAP");
            System.out.println("Press 4 for NOTA");
            partyNo = sc.nextInt();
            sc.nextLine();
            switch (partyNo) {
                case 1 -> printReceipt("Congress");
                case 2 -> printReceipt("BJP");
                case 3 -> printReceipt("AAP");
                case 4 -> printReceipt("NOTA");
                default -> throw new Exception("You chose an incorrect option, please try again");
            }
		} catch (Exception e) {
			System.out.println(e);
			main(null);
		}
    }
	
    
    public void printReceipt(String party) {
    	try {
        	System.out.println("Your vote submitted to "+party);
            System.out.println();
            System.out.println();
            System.out.println("********** Receipt **********");
            System.out.println();
            System.out.println("Name: " + name);
            System.out.println("Father's Name: " + fname);
            System.out.println(idType + ": " + idNo);
            System.out.println("You have voted for " + party);
		} catch (Exception e) {
			System.out.println("Issue in Print Receipt "+e);
		}
    }
	
    
	public static void main(String[] args) {
		VotingUtility ob = new VotingUtility();
		ob.basicDetails();
	}

}
