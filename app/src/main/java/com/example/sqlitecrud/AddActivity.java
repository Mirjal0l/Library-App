package com.example.sqlitecrud;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddActivity extends AppCompatActivity {
    private EditText book_title, book_author, book_pages;
    private Button add_button;
    private MyDBHelper myDBHelper;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        book_title = findViewById(R.id.book_title);
        book_author = findViewById(R.id.book_author);
        book_pages = findViewById(R.id.book_pages);
        add_button = findViewById(R.id.add_book_btn);

        myDBHelper = new MyDBHelper(AddActivity.this);

        add_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myDBHelper.addBook(book_title.getText().toString(),
                        book_author.getText().toString(), Integer.parseInt(book_pages.getText().toString()));

                Intent intent = new Intent(AddActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}