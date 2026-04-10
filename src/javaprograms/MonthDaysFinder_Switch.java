package javaprograms;

import java.util.Scanner;

public class MonthDaysFinder_Switch {

    public void run() {
        Scanner scn = new Scanner(System.in);
        System.out.print("Please Enter Month Name: ");
        String input = scn.next();
        this.process(input, scn);
    }

    public void process(String month, Scanner scn) {
        month = month.toLowerCase();
        switch (month) {
            case "february":
            case "feb": {
                System.out.print("Please Enter the year: ");
                int year = scn.nextInt();
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    System.out.println("29 Days in the Month");
                } else {
                    System.out.println("28 Days in the Month");
                }
                break;
            }
            case "january":
            case "jan":
            case "march":
            case "mar":
            case "may":
            case "july":
            case "jul":
            case "august":
            case "aug":
            case "october":
            case "oct":
            case "december":
            case "dec": {
                System.out.println("31 Days in the Month");
                break;
            }
            case "april":
            case "apr":
            case "june":
            case "jun":
            case "september":
            case "sep":
            case "november":
            case "nov": {
                System.out.println("30 Days in the Month");
                break;
            }
            default: {
                System.out.println("Invalid Input! Please enter a valid month name.");
            }
        }
    }

    public static void main(String[] args) {
        MonthDaysFinder_Switch finder = new MonthDaysFinder_Switch();
        finder.run();
    }
}
