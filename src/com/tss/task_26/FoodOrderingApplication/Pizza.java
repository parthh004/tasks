package com.tss.task_26.FoodOrderingApplication;

public class Pizza implements FoodItems {
    private String itemName;
    private double itemPrice;
    private static double totalPrice = 0;
    public static int totalPizza = 0;

    public Pizza(String itemName, double itemPrice) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        totalPrice += getItemPrice()+calculateGST();
    }

    {
        totalPizza++;
    }

    public String getItemName() {
        return itemName;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public static double getTotalPrice() {
        return totalPrice;
    }

    public static int getTotalPizza() {
        return totalPizza;
    }

    @Override
    public void displayBill() {
        System.out.println("total bill for pizza is: " + (float)totalPrice + " (" + totalPizza + ")");
    }

    @Override
    public double calculateGST() {
        double gst = 0.05;
        double total = (getItemPrice() * gst) / 100;
        return Math.round(total * 100.00) / 100.00;
    }
}
