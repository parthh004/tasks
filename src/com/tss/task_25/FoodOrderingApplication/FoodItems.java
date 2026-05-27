package com.tss.task_25.FoodOrderingApplication;

public abstract class FoodItems {
    private String itemName;
    private double itemPrice;

    public FoodItems() {
    }
    public FoodItems(String itemName, double itemPrice) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(double itemPrice) {
        this.itemPrice = itemPrice;
    }

    public abstract void displayBill();
    public abstract double calculateGST();

}
