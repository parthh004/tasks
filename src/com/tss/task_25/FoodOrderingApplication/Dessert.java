package com.tss.task_25.FoodOrderingApplication;

public class Dessert extends FoodItems{
    private static double totalPrice = 0;
    public static int totalDessert = 0;
    {
        totalPrice += super.getItemPrice()+calculateGST();
        totalDessert++;
    }

    public Dessert() {
    }

    @Override
    public void displayBill() {
        System.out.println("total bill for dessert is: " + (float)totalPrice + " (" + totalDessert + ")");
    }

    @Override
    public double calculateGST() {
        double gst = 0.08;
        double total = (super.getItemPrice() * gst) / 100;
        return Math.round(total * 100.00) / 100.00;
    }

    public Dessert(String itemName, double itemPrice) {
        super(itemName, itemPrice);
    }
}
