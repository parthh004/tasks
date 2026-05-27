package com.tss.task_26.FoodOrderingApplication;

public class Dessert implements FoodItems {
    private String itemName;
    private double itemPrice;
    private static double totalPrice = 0;
    public static int totalDessert = 0;


    public String getItemName() {
        return itemName;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public static double getTotalPrice() {
        return totalPrice;
    }

    public static int getTotalDessert() {
        return totalDessert;
    }

    public Dessert(String itemName, double itemPrice) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        totalPrice += getItemPrice()+calculateGST();
    }
    {
        totalDessert++;
    }

    @Override
    public void displayBill() {
        System.out.println("total bill for dessert is: " + (float)totalPrice + " (" + totalDessert + ")");
    }

    @Override
    public double calculateGST() {
        double gst = 0.08;
        double total = (getItemPrice() * gst) / 100;
        return Math.round(total * 100.00) / 100.00;
    }

}
