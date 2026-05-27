package com.tss.task_26.FoodOrderingApplication;

public class Burger implements FoodItems {
    private String itemName;
    private double itemPrice;
    private static double totalPrice = 0;
    public static int totalBurger = 0;

    public String getItemName() {
        return itemName;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public static double getTotalPrice() {
        return totalPrice;
    }

    public static int getTotalBurger() {
        return totalBurger;
    }

    public Burger(String itemName, double itemPrice) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        totalPrice += getItemPrice() + calculateGST();
    }

    {
        totalBurger++;
    }

    @Override
    public void displayBill() {
        System.out.println("total bill for burger is: " + (float)totalPrice+ " (" + totalBurger + ")");
    }

    @Override
    public double calculateGST() {
        double gst = 0.02;
        double total = (getItemPrice() * gst) / 100;
        return Math.round(total * 100.00) / 100.00;
    }
}
