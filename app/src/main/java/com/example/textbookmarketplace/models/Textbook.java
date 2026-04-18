package com.example.textbookmarketplace.models;

import com.example.textbookmarketplace.interfaces.Listable;

public class Textbook extends Item implements Listable {
    private String author;
    private int copies;
    private String bankingInfo;
    private String isbn;

    public Textbook(String title, String author, String isbn,
                    double price, int copies,
                    String sellerName, String bankingInfo) {
        super(title, price, sellerName);
        this.author = author;
        this.isbn = isbn;
        this.copies = copies;
        this.bankingInfo = bankingInfo;
    }

    @Override
    public String getSummary() {
        return title + " by " + author + " — R" + price;
    }

    @Override
    public void listItem() {}

    @Override
    public String getDetails() {
        return "Title: " + title + "\nAuthor: " + author +
                "\nISBN: " + isbn + "\nPrice: R" + price +
                "\nCopies: " + copies + "\nSeller: " + sellerName;
    }

    @Override
    public boolean isDuplicate(Object other) {
        if (other instanceof Textbook) {
            Textbook t = (Textbook) other;
            return this.isbn.equalsIgnoreCase(t.isbn) &&
                    this.sellerName.equalsIgnoreCase(t.sellerName);
        }
        return false;
    }

    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getCopies() { return copies; }
    public String getBankingInfo() { return bankingInfo; }
}