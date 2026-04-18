package com.example.textbookmarketplace.models;

public abstract class Item {
    protected String title;
    protected double price;
    protected String sellerName;

    public Item(String title, double price, String sellerName) {
        this.title = title;
        this.price = price;
        this.sellerName = sellerName;
    }

    public abstract String getSummary();

    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public String getSellerName() { return sellerName; }
}