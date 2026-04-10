package arrayprograms;

import java.util.Scanner;

public class VoterValidation {
    Scanner sc = new Scanner(System.in);
    String name, mobile, ID, idNo, candidate;
    

    public void run() {
    	name=""; mobile=""; ID=""; idNo=""; candidate="";
        System.out.print("Please Enter your Name: ");
        name = sc.nextLine();

        System.out.print("Please Enter your Mobile No.: ");
        mobile = sc.next();
        sc.nextLine();
        
        System.out.print("Please enter your Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        
        if (age < 18) {
            System.out.println("You are not eligible to vote. Please try again.");
            System.out.println();
            run();
        } else {
            voting();
        }
    }

    public void voting() {
        System.out.println("Please Choose an ID Proof to Proceed.");
        System.out.println("Press 1 for Voter ID.");
        System.out.println("Press 2 for Aadhaar No.");
        int idOpt = sc.nextInt();
        sc.nextLine();
        switch (idOpt) {
            case 1: {
            	ID = "Voter ID";
                voter();
                break;
            }
            case 2: {
            	ID = "Aadhaar No";
                aadhaar();
                break;
            }
            default: {
                System.out.println("You chose an incorrect option, please try again");
                System.out.println();
                run();
            }
        }
    }

    public void voter() {
        System.out.print("Please enter your "+ID+" number: ");
        idNo = sc.next();
        sc.nextLine();
        if (idNo.equals("ABC12345")) {
            chooseCandidate();
        } else {
            tryAgain();
        }
    }

    public void aadhaar() {
        System.out.print("Please enter your "+ID+" number: ");
        idNo = sc.next();
        sc.nextLine();
        if (idNo.equals("111122223333")) {
            chooseCandidate();
        } else {
            tryAgain();
        }
    }

    public void chooseCandidate() {
        System.out.println("Choose your candidate to vote:");
        System.out.println("Press 1 to vote AAP");
        System.out.println("Press 2 to vote BJP");
        System.out.println("Press 3 to vote INC");
        int voteTo = sc.nextInt();
        sc.nextLine();
        switch (voteTo) {
            case 1: {
                candidate = "Arvind Kejriwal";
                System.out.println("You have Voted Successfully!");
                receipt();
                break;
            }
            case 2: {
                candidate = "Narendra Modi";
                System.out.println("You have Voted Successfully!");
                receipt();
                break;
            }
            case 3: {
                candidate = "Rahul Gandhi";
                System.out.println("You have Voted Successfully!");
                receipt();
                break;
            }
            default: {
                System.out.println("You chose an incorrect option, please try again");
                run();
            }
        }
    }

    public void tryAgain() {
        System.out.println("Record not found! Try Again.");
        System.out.println();
        run();
    }

    public void receipt() {
        System.out.println();
        System.out.println("Name: " + name);
        System.out.println("Mobile No.: " + mobile);
        System.out.println(ID + ": " + idNo);
        System.out.println("You voted for " + candidate);
    }

    public static void main(String[] args) {
        VoterValidation ob = new VoterValidation();
        ob.run();
    }
}
