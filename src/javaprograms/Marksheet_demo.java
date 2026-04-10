package javaprograms;

import java.util.Scanner;

public class Marksheet_demo {

    String name, fatherName, rollNo, college, course, division;
    int hindi, english, maths, science, computer, totalMarks;
    double percentage;

    public void userInput() {

        Scanner scn = new Scanner(System.in);

        System.out.print("Enter your name: ");
        name = scn.nextLine();

        System.out.print("Enter your father's name: ");
        fatherName = scn.nextLine();

        System.out.print("Enter your roll number: ");
        rollNo = scn.next();
        scn.nextLine();

        System.out.print("Enter your college name: ");
        college = scn.nextLine();

        System.out.print("Enter your course name: ");
        course = scn.nextLine();

        System.out.print("Enter marks for Hindi: ");
        hindi = scn.nextInt();

        System.out.print("Enter marks for English: ");
        english = scn.nextInt();

        System.out.print("Enter marks for Maths: ");
        maths = scn.nextInt();

        System.out.print("Enter marks for Science: ");
        science = scn.nextInt();

        System.out.print("Enter marks for Computer: ");
        computer = scn.nextInt();

        totalMarks = hindi + english + maths + science + computer;
        percentage = (double) totalMarks / 500 * 100;

        if (hindi > 100 || english > 100 || maths > 100 || science > 100 || computer > 100) {
            System.out.println();
            System.out.print("Error: You have entered more than 100 marks for a subject.");
        } else if (hindi < 33 || english < 33 || maths < 33 || science < 33 || computer < 33) {
            System.out.println();
            System.out.print("Status: Fail");
        } else {

            if (percentage >= 60) {
                division = "First Division";
            } else if (percentage >= 45) {
                division = "Second Division";
            } else {
                division = "Third Division";
            }
            this.printMarksheet();

        }
        scn.close();
    }

    public void printMarksheet() {

        System.out.println();
        System.out.println("----------- Marksheet -----------");
        System.out.println("Name: " + name);
        System.out.println("Father's Name: " + fatherName);
        System.out.println("College: " + college);
        System.out.println("Roll No: " + rollNo);
        System.out.println("University: " + course);
        System.out.println("---------------------------------");
        System.out.println("Subject                     Marks");
        System.out.println("---------------------------------");
        System.out.println("Hindi                        " + hindi);
        System.out.println("English                      " + english);
        System.out.println("Maths                        " + maths);
        System.out.println("science                      " + science);
        System.out.println("Computer                     " + computer);
        System.out.println("---------------------------------");
        System.out.println("Total Marks:    " + totalMarks + "/500");
        System.out.println("Percentage:     " + percentage);
        System.out.println("Division:       " + division);
        System.out.println("---------------------------------");
    }

    public static void main(String[] args) {

        Marksheet_demo obj = new Marksheet_demo();
        obj.userInput();

    }
}