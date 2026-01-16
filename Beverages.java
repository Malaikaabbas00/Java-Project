package malaika;

import java.util.Scanner;

public class Beverages extends Shop {
    // Declare scanner to take input
    Scanner sc = new Scanner(System.in);

    protected int[] order = new int[10];
    protected int[] qty = new int[10];
    private int i = -1;
    private int[] bill = new int[10];
    private int y = -1;

    // Show beverage menu and take order
    int beverages() {
        i++;
        System.out.println("Beverage MENU");
        System.out.println("    SOFT DRINKS");
        System.out.println("1- Cocacola            100/pkr");
        System.out.println("2- Pepsi               120/pkr");
        System.out.println("3- 7up                 90/pkr");
        System.out.println("4- Sprite              80/pkr");
        System.out.println("    ICED TEA");
        System.out.println("5- lemon               200/pkr");
        System.out.println("6- Peach               300/pkr");
        System.out.println("7- Raspberry           500/pkr");
        System.out.println("    COFFEE");
        System.out.println("8- Mocha               600/pkr");
        System.out.println("9- Caramel             450/pkr");
        System.out.println("10- White Chocolate    150/pkr");
        System.out.println("11- Select 11 if you want to exit");
        System.out.println("Please enter your choice");

        order[i] = sc.nextInt();
        return order[i];
    }

    // Calculate beverage bill
    int beveragebill() {
        y++;
        System.out.println("Enter Quantity:");
        qty[y] = sc.nextInt();

        switch (order[y]) {
            case 1:
                bill[y] = qty[y] * 100;
                break;
            case 2:
                bill[y] = qty[y] * 120;
                break;
            case 3:
                bill[y] = qty[y] * 90;
                break;
            case 4:
                bill[y] = qty[y] * 80;
                break;
            case 5:
                bill[y] = qty[y] * 200;
                break;
            case 6:
                bill[y] = qty[y] * 300;
                break;
            case 7:
                bill[y] = qty[y] * 500;
                break;
            case 8:
                bill[y] = qty[y] * 600;
                break;
            case 9:
                bill[y] = qty[y] * 450;
                break;
            case 10:
                bill[y] = qty[y] * 150;
                break;
            default:
                bill[y] = 0;
        }

        return bill[y];
    }

    // Get the name of beverage based on ID
    String getBeverageName(int foodid) {
        switch (foodid) {
            case 1:
                return "Cocacola";
            case 2:
                return "Pepsi";
            case 3:
                return "7up";
            case 4:
                return "Sprite";
            case 5:
                return "Lemon";
            case 6:
                return "Peach";
            case 7:
                return "Raspberry";
            case 8:
                return "Mocha";
            case 9:
                return "Caramel";
            case 10:
                return "White Chocolate";
            default:
                return "Unknown";
        }
    }

    // Get the quantity of a beverage
    int getBeverageQuantity() {
        return qty[y];
    }

    // Display order details
    void display() {
        for (int j = 0; j <= y; j++) {
            System.out.println(qty[j] + "  " + getBeverageName(order[j]) + "     " +
                               qty[j] + "*price=" + bill[j] + " (Beverages)");
        }
    }
}
