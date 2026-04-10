package javaprograms;

import java.util.Scanner;

public class VishalMegaMart {

    public void WelcomeMessage() {
        System.out.println();
        System.out.println("  +-------------------------------------------------+");
        System.out.println("  | Welcome to Vishal Mega Mart Self-Billing System |");
        System.out.println("  +-------------------------------------------------+");
        System.out.println();
    }

    public void billing() {
        Scanner scanner = new Scanner(System.in);
        WelcomeMessage();

        System.out.print("Please Enter your Name: ");
        String name = scanner.nextLine();
        System.out.print("Please Enter your Mobile No.: ");
        long mobile = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Please Enter the first product Name: ");
        String product1 = scanner.nextLine();
        System.out.print("Please Enter the first product Price: ");
        float price1 = scanner.nextFloat();
        scanner.nextLine();

        System.out.print("Please Enter the second product Name: ");
        String product2 = scanner.nextLine();
        System.out.print("Please Enter the second product Price: ");
        float price2 = scanner.nextFloat();
        float taxable = price1 + price2;

        float gstRate = calculateGST(taxable);
        float gst = (taxable * gstRate) / 100;
        float total = gst + taxable;

        displayBill(name, mobile, product1, price1, product2, price2, taxable, gstRate, gst, total);

        scanner.close();
    }

    public float calculateGST(float price) {
        if (price >= 2000) {
            return 18;
        } else if (price >= 1000) {
            return 10;
        } else {
            return 5;
        }
    }

    public void displayBill(String name, long mobile, String product1, float price1, String product2, float price2,
                             float taxable, float gstRate, float gst, float total) {
        System.out.println();
        System.out.println();
        System.out.println("********** VISHAL MEGA MART **********");
        System.out.println("--------------------------------------");
        System.out.println("Customer Name: " + name);
        System.out.println("Mobile No.: " + mobile);
        System.out.println("--------------------------------------");
        System.out.println("Item Name                    Price (₹)");
        System.out.println("--------------------------------------");
        System.out.println(product1 + "                           " + price1);
        System.out.println(product2 + "                           " + price2);
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("--------------------------------------");
        System.out.println("Subtotal:                      " + taxable);
        System.out.println("GST (" + gstRate + "%):                    " + gst);
        System.out.println("--------------------------------------");
        System.out.println("Total Amount:                  " + total);
        System.out.println("--------------------------------------");
        System.out.println("**************************************");
        System.out.println("    Thank you for shopping with us    ");
        System.out.println("**************************************");
    }

    public static void main(String[] args) {
        VishalMegaMart obj = new VishalMegaMart();
        obj.billing();
    }
}
