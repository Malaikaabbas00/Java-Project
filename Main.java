package malaika;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String nextCustomerAvailability;
        Customer c = new Customer();
        int customerId = c.assignid(); // Assign an initial ID

        Scanner sc = new Scanner(System.in); // Initialize Scanner once

        do {
            StringBuilder beverageNames = new StringBuilder();
            StringBuilder beverageQuantities = new StringBuilder();
            StringBuilder breakfastNames = new StringBuilder();
            StringBuilder breakfastQuantities = new StringBuilder();
            StringBuilder lunchNames = new StringBuilder();
            StringBuilder lunchQuantities = new StringBuilder();
            StringBuilder snacksNames = new StringBuilder();
            StringBuilder snacksQuantities = new StringBuilder();

            int bill = 0, finalBill = 0;
            int tax = 0;
            String finalChoice;

            customerId++;  // Increment customerId before using it
            Snacks s = new Snacks(); // Assuming Snacks class is defined elsewhere

            do {
                int choice = s.menu();  // Get menu choice from Snacks object
                int order;

                switch (choice) {
                    case 1:
                        order = s.beverages();
                        if (order < 0 || order > 10) {
                            System.out.println("Invalid choice in beverages.");
                            break;
                        }
                        bill += s.beveragebill();

                        if (beverageNames.length() > 0) {
                            beverageNames.append(", ");
                            beverageQuantities.append(", ");
                        }
                        beverageNames.append(s.getBeverageName(order));
                        beverageQuantities.append(s.getBeverageQuantity());
                        break;

                    case 2:
                        order = s.breakfast();
                        if (order < 0 || order > 7) {
                            System.out.println("Invalid choice in breakfast.");
                            break;
                        }
                        bill += s.breakfastBill();

                        if (breakfastNames.length() > 0) {
                            breakfastNames.append(", ");
                            breakfastQuantities.append(", ");
                        }
                        breakfastNames.append(s.getBreakfastName(order));
                        breakfastQuantities.append(s.getBreakfastQuantity());
                        break;

                    case 3:
                        order = s.lunch();
                        if (order < 0 || order > 4) {
                            System.out.println("Invalid choice in lunch.");
                            break;
                        }
                        bill += s.lunchBill();

                        if (lunchNames.length() > 0) {
                            lunchNames.append(", ");
                            lunchQuantities.append(", ");
                        }
                        lunchNames.append(s.getLunchName(order));
                        lunchQuantities.append(s.getLunchQuantity());
                        break;

                    case 4:
                        order = s.snacks();
                        if (order < 0 || order > 4) {
                            System.out.println("Invalid choice in snacks.");
                            break;
                        }
                        bill += s.snacksBill();

                        if (snacksNames.length() > 0) {
                            snacksNames.append(", ");
                            snacksQuantities.append(", ");
                        }
                        snacksNames.append(s.getSnacksName(order));
                        snacksQuantities.append(s.getSnacksQuantity());
                        break;

                    default:
                        System.out.println("Invalid choice.");
                        break;
                }

                System.out.println("Would you like to order something else? (yes/no)");
                finalChoice = sc.next();

            } while (finalChoice.equalsIgnoreCase("yes"));

            // Calculate tax and final bill
            tax = (bill * 10) / 100;
            finalBill = bill + tax;

            // Print the bill receipt
            System.out.println("BILL RECEIPT");
            System.out.println("CUSTOMER ID      " + customerId);
            s.display();  // Assuming display method prints the ordered items
            System.out.println("Bill without tax    " + bill);
            System.out.println("10% Tax             " + tax);
            System.out.println("Bill with tax       " + finalBill);
            System.out.println("THANK YOU FOR VISITING\n");

            // Save the bill data to the database
//            DBConnectivity.insertBill(
//                    customerId,
//                    beverageNames.toString(), beverageQuantities.toString(),
//                    breakfastNames.toString(), breakfastQuantities.toString(),
//                    lunchNames.toString(), lunchQuantities.toString(),
//                    snacksNames.toString(), snacksQuantities.toString(),
//                    bill, tax, finalBill);

            // Ask if the next customer is available
            System.out.println("Is the next customer available? (yes/no) ");
            nextCustomerAvailability = sc.next();

        } while (nextCustomerAvailability.equalsIgnoreCase("yes"));

       
//        sc.close();
        Filehandling fh=new Filehandling();
        fh.filecreation();
        
    }
}
