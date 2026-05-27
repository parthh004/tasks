package com.tss.task_25.FoodOrderingApplication;

public class Pizza extends FoodItems{
    private static double totalPrice = 0;
    public static int totalPizza = 0;
    {
        totalPrice += super.getItemPrice()+calculateGST();
        totalPizza++;
    }

    public Pizza() {
    }

    @Override
    public void displayBill() {
        System.out.println("total bill for pizza is: " + (float)totalPrice + " (" + totalPizza + ")");
    }

    @Override
    public double calculateGST() {
        double gst = 0.05;
        double total = (super.getItemPrice() * gst) / 100;
        return Math.round(total * 100.00) / 100.00;
    }

    public Pizza(String itemName, double itemPrice) {
        super(itemName, itemPrice);
    }
}
