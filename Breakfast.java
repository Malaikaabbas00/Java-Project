package malaika;

import java.util.Scanner;

public class Breakfast extends Beverages {
    protected int order1[] = new int[10];
    protected int qty1[] = new int[10];
    private int i = -1;
    private int y = -1;
    private int bill[] = new int[10];
    Scanner sc = new Scanner(System.in); // Explicitly declare Scanner

    // Method to take breakfast orders
    int breakfast() {
        i++;
        System.out.println("BREAKFAST MENU");
        System.out.println("1- Pastry              200/pkr");
        System.out.println("2- Muffin              300/pkr");
        System.out.println("3- Yogurt              250/pkr");
        System.out.println("4- Omelet              60/pkr");
        System.out.println("5- Pancake             200/pkr");
        System.out.println("6- French Toast        350/pkr");
        System.out.println("7- Sandwich            100/pkr");
        System.out.println("8- Select 8 if you don't want to order");
        System.out.println("Please enter your choice:");
        order1[i] = sc.nextInt();
        return order1[i];
    }

    // Method to calculate breakfast bill
    int breakfastBill() {
        y++;
        System.out.println("Enter Quantity:");
        qty1[y] = sc.nextInt();
        switch (order1[y]) {
            case 1: 
                bill[y] = qty1[y] * 200; 
                break;
            case 2: 
                bill[y] = qty1[y] * 300; 
                break;
            case 3: 
                bill[y] = qty1[y] * 250; 
                break;
            case 4: 
                bill[y] = qty1[y] * 60; 
                break;
            case 5: 
                bill[y] = qty1[y] * 200; 
                break;
            case 6: 
                bill[y] = qty1[y] * 350; 
                break;
            case 7: 
                bill[y] = qty1[y] * 100; 
                break;
            default: 
                bill[y] = 0;
        }
        return bill[y];
    }

    // Method to get the name of the breakfast item
    String getBreakfastName(int foodid) {
        switch (foodid) {
            case 1: return "Pastry";
            case 2: return "Muffin";
            case 3: return "Yogurt";
            case 4: return "Omelet";
            case 5: return "Pancake";
            case 6: return "French Toast";
            case 7: return "Sandwich";
            default: return "Unknown";
        }
    }

    // Method to get the quantity of breakfast items ordered
    int getBreakfastQuantity() {
        return qty1[y];
    }

    // Display breakfast orders and their details
    void display() {
        super.display(); // Assuming display() method is in the 'Beverages' class
        for (int j = 0; j <= y; j++) {
            System.out.println(qty1[j] + "  " + getBreakfastName(order1[j]) + "     " +
                    qty1[j] + "*price=" + bill[j] + " (Breakfast) ");
        }
    }
}
