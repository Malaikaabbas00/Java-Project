package malaika;

import java.util.Scanner;

public class Shop {
    protected int choice;
    Scanner sc = new Scanner(System.in);

    int menu() {
        System.out.println("CAFETERIA MENU");
        System.out.println("MAIN CATEGORIES");
        System.out.println("1-Beverages");
        System.out.println("2-Breakfast Items");
        System.out.println("3-Lunch Items");
        System.out.println("4-Snacks");
        System.out.println("What would you like to order?");
        choice = sc.nextInt();
        return choice;
    }
}
