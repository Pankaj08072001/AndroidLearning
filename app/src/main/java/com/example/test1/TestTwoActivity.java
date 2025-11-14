package com.example.test1;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TestTwoActivity extends AppCompatActivity {

    ArrayList<ContactModel> al = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test_two);
        enableButton();

        RecyclerView recyclerView = findViewById(R.id.recyclerContact);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        al.add(new ContactModel("View One"));
        al.add(new ContactModel("View Two"));
        al.add(new ContactModel("View Three"));
        al.add(new ContactModel("View Four"));
        al.add(new ContactModel("View Five"));
        al.add(new ContactModel("View Six"));
        al.add(new ContactModel("View Seven"));
        al.add(new ContactModel("View Eight"));
        al.add(new ContactModel("View Nine"));
        al.add(new ContactModel("View Ten"));
        al.add(new ContactModel("View Eleven"));
        al.add(new ContactModel("View Twelve"));
        al.add(new ContactModel("View Thirteen"));
        al.add(new ContactModel("View Fourteen"));
        al.add(new ContactModel("View Fifteen"));
        al.add(new ContactModel("view sixteen"));
        al.add(new ContactModel("View seventeen"));
        al.add(new ContactModel("View eighteen"));
        al.add(new ContactModel("View nineteen"));
        al.add(new ContactModel("View twenty"));

        RecyclerNameAdapter adapter = new RecyclerNameAdapter(this, al);
        recyclerView.setAdapter(adapter);

    }
    private void enableButton() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // Go back to previous Activity
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
