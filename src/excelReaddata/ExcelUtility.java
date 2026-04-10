package excelReaddata;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	Scanner sc = new Scanner(System.in);
	String path = "C:\\Users\\Aakash\\Documents\\eclipse-workspace\\Aakash Kumar\\TestData\\Testdata.xlsx";
	ArrayList<String> aadhaar = new ArrayList<String>();
	ArrayList<String> voter = new ArrayList<String>();
	int id=0;
	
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
	
	public void exceltolist(int count) {
		try {
			for(int i=0;i<=count;i++) {
				aadhaar.add(getReaddata(path,0,1,i));
				voter.add(getReaddata(path,0,2,i));
			}	
		} catch (Exception e) {
			System.out.println("Issue in copy data from excel to Arraylist "+e);
		}
	}
	
	public void run() {
		try {
			exceltolist(10);
			System.out.println("Press 1 to Search the Voter ID number");
			System.out.println("Press 2 to Search the Aadhaar number");
			id=sc.nextInt();
			switch(id) {
			case 1 -> validate(voter, "Voter ID");
			case 2 -> validate(aadhaar, "Aadhaar");
			default -> throw new Exception("Invalid Input Please choose for the given options");
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	
	public void validate(ArrayList<String> id, String idtype) {
		try {
			System.out.println("Enter the " +idtype+ " number to search in the database");
			String input=sc.next();
			System.out.println();
			if(id.contains(input.toUpperCase())) {
				System.out.println("Match found");
			}
			else {
				System.out.println("Match not found");
			}
		} catch (Exception e) {
			System.out.println("Issue in validate "+e);
		} finally {
			printlist(id);
		}
	}
	
	public void printlist(ArrayList<String> id) {
		try {
			System.out.println();
			for(String out:id) {
				System.out.println(out);
			}
		} catch (Exception e) {
			System.out.println("Issue in Print List "+e);
		}
	}
	
	public static void main(String[] args) {
		ExcelUtility ob  =new  ExcelUtility();
		ob.run();	
	}
}