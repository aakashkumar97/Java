package javaprograms;

import java.util.Scanner;

public class MonthDaysFinder_IfElse {

    public void run() {
        Scanner scn = new Scanner(System.in);
        System.out.print("Please Enter Month Name: ");
        String input = scn.next();
        this.process(input, scn);
    }

        public void process(String month, Scanner scn){
        if (month.equalsIgnoreCase("February") || month.equalsIgnoreCase("Feb")) {
            System.out.print("Please Enter the year: ");
            int year = scn.nextInt();
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println("29 Days in the Month");
            } else {
                System.out.println("28 Days in the Month");
            }
        } else if (month.equalsIgnoreCase("January") || month.equalsIgnoreCase("Jan") || month.equalsIgnoreCase("March") || month.equalsIgnoreCase("Mar") || month.equalsIgnoreCase("May") || month.equalsIgnoreCase("July") || month.equalsIgnoreCase("Jul") || month.equalsIgnoreCase("August") || month.equalsIgnoreCase("Aug") || month.equalsIgnoreCase("October") || month.equalsIgnoreCase("Oct") || month.equalsIgnoreCase("December") || month.equalsIgnoreCase("Dec")) {
            System.out.println("31 Days in the Month");
        } else if(month.equalsIgnoreCase("April")||month.equalsIgnoreCase("Apr")||month.equalsIgnoreCase("June")||month.equalsIgnoreCase("Jun")||month.equalsIgnoreCase("September")||month.equalsIgnoreCase("Sep")||month.equalsIgnoreCase("November")||month.equalsIgnoreCase("Nov")) {
            System.out.println("30 Days in the Month");
        } else{
            System.out.println("Invalid Input! Please enter a valid month name.");
        }
    }
    public static void main(String[] args) {
        MonthDaysFinder_IfElse finder= new MonthDaysFinder_IfElse();
        finder.run();
    }
}
