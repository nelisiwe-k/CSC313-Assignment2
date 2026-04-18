package com.example.textbookmarketplace.models;

import com.example.textbookmarketplace.exceptions.DuplicateTextbookException;
import java.util.ArrayList;

public class TextbookRepository {
    private static TextbookRepository instance;
    private ArrayList<Textbook> textbooks = new ArrayList<>();

    private TextbookRepository() {}

    public static TextbookRepository getInstance() {
        if (instance == null) instance = new TextbookRepository();
        return instance;
    }

    public void addTextbook(Textbook t) throws DuplicateTextbookException {
        for (Textbook existing : textbooks) {
            if (existing.isDuplicate(t)) {
                throw new DuplicateTextbookException(
                        "This textbook is already listed by this seller!");
            }
        }
        textbooks.add(t);
    }

    public ArrayList<Textbook> getAll() { return textbooks; }

    public ArrayList<Textbook> search(String query) {
        ArrayList<Textbook> results = new ArrayList<>();
        for (Textbook t : textbooks) {
            if (t.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                    t.getSellerName().toLowerCase().contains(query.toLowerCase())) {
                results.add(t);
            }
        }
        return results;
    }
}