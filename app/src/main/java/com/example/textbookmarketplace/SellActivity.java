package com.example.textbookmarketplace;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.textbookmarketplace.exceptions.DuplicateTextbookException;
import com.example.textbookmarketplace.exceptions.InvalidTextbookException;
import com.example.textbookmarketplace.models.Textbook;
import com.example.textbookmarketplace.models.TextbookRepository;

public class SellActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sell);

        EditText etTitle   = findViewById(R.id.etTitle);
        EditText etAuthor  = findViewById(R.id.etAuthor);
        EditText etIsbn    = findViewById(R.id.etIsbn);
        EditText etPrice   = findViewById(R.id.etPrice);
        EditText etCopies  = findViewById(R.id.etCopies);
        EditText etSeller  = findViewById(R.id.etSeller);
        EditText etBanking = findViewById(R.id.etBanking);
        Button btnSubmit   = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            try {
                String title   = etTitle.getText().toString().trim();
                String author  = etAuthor.getText().toString().trim();
                String isbn    = etIsbn.getText().toString().trim();
                String seller  = etSeller.getText().toString().trim();
                String banking = etBanking.getText().toString().trim();

                if (title.isEmpty() || author.isEmpty() || isbn.isEmpty()
                        || seller.isEmpty() || banking.isEmpty()) {
                    throw new InvalidTextbookException("All fields are required!");
                }

                double price  = Double.parseDouble(etPrice.getText().toString());
                int copies    = Integer.parseInt(etCopies.getText().toString());

                if (price <= 0 || copies <= 0) {
                    throw new InvalidTextbookException(
                            "Price and copies must be greater than zero!");
                }

                Textbook book = new Textbook(title, author, isbn,
                        price, copies, seller, banking);
                TextbookRepository.getInstance().addTextbook(book);

                Toast.makeText(this,
                        "Textbook listed successfully!", Toast.LENGTH_SHORT).show();
                finish();

            } catch (DuplicateTextbookException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            } catch (InvalidTextbookException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            } catch (NumberFormatException e) {
                Toast.makeText(this,
                        "Enter valid numbers for price and copies",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}