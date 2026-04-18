package com.example.textbookmarketplace;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.textbookmarketplace.models.Textbook;
import com.example.textbookmarketplace.models.TextbookRepository;
import java.util.ArrayList;

public class BrowseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse);

        ListView listView = findViewById(R.id.listViewBooks);
        ArrayList<Textbook> books = TextbookRepository.getInstance().getAll();

        if (books.isEmpty()) {
            ArrayList<String> empty = new ArrayList<>();
            empty.add("No textbooks listed yet.");
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, empty);
            listView.setAdapter(adapter);
        } else {
            ArrayList<String> display = new ArrayList<>();
            for (Textbook t : books) {
                display.add(t.getSummary());
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, display);
            listView.setAdapter(adapter);

            listView.setOnItemClickListener((parent, view, position, id) -> {
                Textbook selected = books.get(position);
                new androidx.appcompat.app.AlertDialog.Builder(this)
                        .setTitle(selected.getTitle())
                        .setMessage(selected.getDetails())
                        .setPositiveButton("OK", null)
                        .show();
            });
        }
    }
}