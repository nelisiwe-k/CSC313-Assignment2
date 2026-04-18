package com.example.textbookmarketplace;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.textbookmarketplace.models.Textbook;
import com.example.textbookmarketplace.models.TextbookRepository;
import java.util.ArrayList;

public class SearchActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        EditText etSearch = findViewById(R.id.etSearch);
        Button btnSearch  = findViewById(R.id.btnSearch);
        ListView listView = findViewById(R.id.listViewResults);

        btnSearch.setOnClickListener(v -> {
            String query = etSearch.getText().toString().trim();
            ArrayList<Textbook> results =
                    TextbookRepository.getInstance().search(query);

            if (results.isEmpty()) {
                ArrayList<String> none = new ArrayList<>();
                none.add("No results found.");
                listView.setAdapter(new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1, none));
            } else {
                ArrayList<String> display = new ArrayList<>();
                for (Textbook t : results) {
                    display.add(t.getSummary());
                }
                listView.setAdapter(new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1, display));

                listView.setOnItemClickListener((parent, view, position, id) -> {
                    Textbook selected = results.get(position);
                    new androidx.appcompat.app.AlertDialog.Builder(this)
                            .setTitle(selected.getTitle())
                            .setMessage(selected.getDetails())
                            .setPositiveButton("OK", null)
                            .show();
                });
            }
        });
    }
}