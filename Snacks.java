package malaika;

import java.util.Scanner;

public class Snacks extends Lunch {
    private int order3[] = new int[10];
    private int qty3[] = new int[10];
    private int i = -1;
    private int y = -1;
    private int bill[] = new int[10];
    Scanner sc = new Scanner(System.in); // Declare Scanner here explicitly

    // Method to take snack orders
    int snacks() {
        i++;
        System.out.println("SNACKS MENU");
        System.out.println("1- Chips          100/pkr");
        System.out.println("2- Cookies        300/pkr");
        System.out.println("3- Brownies       150/pkr");
        System.out.println("4- Popcorn        200/pkr");
        System.out.println("5- Select 5 if you don't want to order");
        System.out.println("Please enter your choice:");
        order3[i] = sc.nextInt();
        return order3[i];
    }

    // Method to calculate bill for snacks
    int snacksBill() {
        y++;
        System.out.println("Enter Quantity:");
        qty3[y] = sc.nextInt();
        switch (order3[y]) {
            case 1: 
                bill[y] = qty3[y] * 100; 
                break;
            case 2: 
                bill[y] = qty3[y] * 300; 
                break;
            case 3: 
                bill[y] = qty3[y] * 150; 
                break;
            case 4: 
                bill[y] = qty3[y] * 200; 
                break;
            default: 
                bill[y] = 0;
        }
        return bill[y];
    }

    // Method to get the name of the snack
    String getSnacksName(int foodid) {
        switch (foodid) {
            case 1: return "Chips";
            case 2: return "Cookies";
            case 3: return "Brownies";
            case 4: return "Popcorn";
            default: return "Unknown";
        }
    }

    // Method to get the quantity of the snack
    int getSnacksQuantity() {
        return qty3[y];
    }

    // Display ordered snacks and their details
    void display() {
        super.display(); // Assuming display() method is in the 'Lunch' class
        for (int j = 0; j <= y; j++) {
            System.out.println(qty3[j] + "  " + getSnacksName(order3[j]) + "     " +
                    qty3[j] + "*price=" + bill[j] + " (Snacks) ");
        }
    }
}
