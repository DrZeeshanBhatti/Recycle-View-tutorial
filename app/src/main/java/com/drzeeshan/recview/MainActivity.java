package com.drzeeshan.recview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TopicAdapter adapter;
    ArrayList<String> topicList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recyclerView);

        // Create dummy data list
        topicList = new ArrayList<>();
        topicList.add("Python Basics");
        topicList.add("Variables & Data Types");
        topicList.add("Loops in Python");
        topicList.add("Functions");
        topicList.add("File Handling");
        topicList.add("Modules & Packages");

        // Set Layout Manager for Recycler View
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Pass list to Adapter
        adapter = new TopicAdapter(topicList);
        recyclerView.setAdapter(adapter);
    }
}