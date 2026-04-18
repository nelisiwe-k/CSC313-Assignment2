package com.example.textbookmarketplace;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnBrowse = findViewById(R.id.btnBrowse);
        Button btnSell = findViewById(R.id.btnSell);
        Button btnSearch = findViewById(R.id.btnSearch);

        btnBrowse.setOnClickListener(v ->
                startActivity(new Intent(this, BrowseActivity.class)));

        btnSell.setOnClickListener(v ->
                startActivity(new Intent(this, SellActivity.class)));

        btnSearch.setOnClickListener(v ->
                startActivity(new Intent(this, SearchActivity.class)));
    }
}