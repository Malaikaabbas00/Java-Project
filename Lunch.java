package malaika;

import java.util.Scanner;

public class Lunch extends Breakfast {
    protected int order2[] = new int[10];
    protected int qty2[] = new int[10];
    private int i = -1;
    private int y = -1;
    private int bill[] = new int[10];
    Scanner sc = new Scanner(System.in); // Explicitly declare Scanner

    // Method to take lunch orders
    int lunch() {
        i++;
        System.out.println("LUNCH MENU");
        System.out.println("1- Pasta                500/pkr");
        System.out.println("2- Soup                 200/pkr");
        System.out.println("3- Hot Wings            250/pkr");
        System.out.println("4- Russian Salad        600/pkr");
        System.out.println("5- Select 5 if you don't want to order");
        System.out.println("Please enter your choice:");
        order2[i] = sc.nextInt();
        return order2[i];
    }

    // Method to calculate bill for lunch
    int lunchBill() {
        y++;
        System.out.println("Enter Quantity:");
        qty2[y] = sc.nextInt();
        switch (order2[y]) {
            case 1: 
                bill[y] = qty2[y] * 500; 
                break;
            case 2: 
                bill[y] = qty2[y] * 200; 
                break;
            case 3: 
                bill[y] = qty2[y] * 250; 
                break;
            case 4: 
                bill[y] = qty2[y] * 600; 
                break;
            default: 
                bill[y] = 0;
        }
        return bill[y];
    }

    // Method to get the name of the lunch item
    String getLunchName(int foodid) {
        switch (foodid) {
            case 1: return "Pasta";
            case 2: return "Soup";
            case 3: return "Hot Wings";
            case 4: return "Russian Salad";
            default: return "Unknown";
        }
    }

    // Method to get the quantity of lunch item ordered
    int getLunchQuantity() {
        return qty2[y];
    }

    // Display ordered lunch items
    void display() {
        super.display(); // Assuming display() method is in the 'Breakfast' class
        for (int j = 0; j <= y; j++) {
            System.out.println(qty2[j] + "  " + getLunchName(order2[j]) + "     " +
                    qty2[j] + "*price=" + bill[j] + " (Lunch) ");
        }
    }
}
