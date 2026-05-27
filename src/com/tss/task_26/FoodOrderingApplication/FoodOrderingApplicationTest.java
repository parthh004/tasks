package com.tss.task_26.FoodOrderingApplication;

import java.util.Scanner;

public class FoodOrderingApplicationTest {
    public static void main(String[] args) {
        int noOfFoodItems = 0;
        FoodItems[] foodItems;
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many foodItems you want to add? ");
        noOfFoodItems = scanner.nextInt();
        foodItems = new FoodItems[noOfFoodItems];
        scanner.nextLine();

        for (int i = 0; i < noOfFoodItems; i++) {
            int choice;
            while (true) {
                System.out.println("""
                        What type of food item you are adding?
                        1. Pizza
                        2. Burger
                        3. Dessert""");
                System.out.print("Your choice: ");
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();

                    scanner.nextLine();
                    String name = "";
                    System.out.print("Enter name of Food: ");
                    name = scanner.nextLine();

                    int price = 0;
                    System.out.print("Enter the price: ");
                    price = scanner.nextInt();

                    switch (choice) {
                        case 1:
                            foodItems[i] = new Pizza(name, price);
                            break;

                        case 2:
                            foodItems[i] = new Burger(name, price);
                            break;

                        case 3:
                            foodItems[i] = new Dessert(name, price);
                            break;

                        default:
                            System.out.println("Invalid choice! Choose 1, 2, or 3.");
                            continue;
                    }
                    break;
                } else {
                    System.out.println("Invalid input! Enter a number.");
                    scanner.next();
                }
            }
            scanner.nextLine();
        }

        FoodItems burgerBill = null;
        FoodItems pizzaBill = null;
        FoodItems dessertBill = null;

        System.out.printf("%-20s %-10s%n", "Item Name", "Price");
        System.out.println("---------------------------------------");
        for (FoodItems pizza : foodItems) {
            if (pizza instanceof Pizza) {
                System.out.printf("%-20s %-10.2f%n", ((Pizza) pizza).getItemPrice(), ((Pizza) pizza).getItemPrice());
                pizzaBill = pizza;
            }
        }
        for (FoodItems burger : foodItems) {
            if (burger instanceof Burger) {
                System.out.printf("%-20s %-10.2f%n", ((Burger) burger).getItemName(), ((Burger) burger).getItemPrice());
                burgerBill = burger;
            }
        }
        for (FoodItems dessert : foodItems) {
            if (dessert instanceof Dessert) {
                System.out.printf("%-20s %-10.2f%n", ((Dessert) dessert).getItemName(), ((Dessert) dessert).getItemPrice());
                dessertBill = dessert;
            }
        }
        System.out.println("---------------------------------------");
        pizzaBill.displayBill();
        System.out.println("---------------------------------------");
        burgerBill.displayBill();
        System.out.println("---------------------------------------");
        dessertBill.displayBill();
    }
}