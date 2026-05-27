package com.tss.task_25.FoodOrderingApplication;

public class Burger extends FoodItems {
    private static double totalPrice = 0;
    public static int totalBurger = 0;
    {
        totalPrice += super.getItemPrice() + calculateGST();
        totalBurger++;
    }

    public Burger() {
    }

    @Override
    public void displayBill() {
        System.out.println("total bill for burger is: " + (float)totalPrice+ " (" + totalBurger + ")");
    }

    @Override
    public double calculateGST() {
        double gst = 0.02;
        double total = (super.getItemPrice() * gst) / 100;
        return Math.round(total * 100.00) / 100.00;
    }

    public Burger(String itemName, double itemPrice) {
        super(itemName, itemPrice);
    }
}
