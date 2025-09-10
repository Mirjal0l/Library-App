package com.example.sqlitecrud;

import static com.example.sqlitecrud.R.id.delete_all;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private FloatingActionButton addBtn;
    private MyDBHelper myDBHelper;
    private ArrayList<Book> books;
    private BookAdapter adapter;
    RecyclerView recyclerView;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.list);
        addBtn = findViewById(R.id.floating_btn);
        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddActivity.class);
                startActivity(intent);
            }
        });

        myDBHelper = new MyDBHelper(MainActivity.this);
        books = new ArrayList<>();
        storeDataInArray();
        adapter = new BookAdapter(books, new BookAdapter.ItemClickListener() {
            @Override
            public void onClick(Book book) {
                Intent intent = new Intent(MainActivity.this, UpdateActivity.class);
                intent.putExtra(getString(R.string.id_key), book.id);
                intent.putExtra(getString(R.string.title_key), book.title);
                intent.putExtra(getString(R.string.author_key), book.author);
                intent.putExtra(getString(R.string.pages_key), book.pages);
                startActivity(intent);
            }
        });
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));

    }

    void storeDataInArray() {
        Cursor cursor = myDBHelper.readAllData();

        if (cursor.getCount() != 0) {
            while (cursor.moveToNext()) {
                books.add(new Book(cursor.getString(0),
                        cursor.getString(1), cursor.getString(2), cursor.getString(3)));
            }

        }

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == delete_all) {
            confirmDialog();
            return true;
        } else if (itemId == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    void confirmDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete All?")
                .setMessage("Are you sure you want to delete all?")
                .setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        MyDBHelper myDB = new MyDBHelper(MainActivity.this);
                        myDB.deleteAllData();
                        recreate();
                    }
                }).setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                });
        builder.create().show();
    }
}