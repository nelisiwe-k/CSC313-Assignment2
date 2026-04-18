package com.example.textbookmarketplace.interfaces;

public interface Listable {
    void listItem();
    String getDetails();
    boolean isDuplicate(Object other);
}