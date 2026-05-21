package com.lusia.przepisypano;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class listaprzepisowActivity extends AppCompatActivity {

    private ArrayList<przepis> przepisArrayList;
    private ListView listViewprzepisy;
    private ArrayAdapter<przepis> arrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listaprzepisow);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        przepisArrayList = repozytoriumprzepisow.zwrocPrzepisy();
        listViewprzepisy = findViewById(R.id.listviewprzepisy);
        arrayAdapter = new ArrayAdapter<>(listaprzepisowActivity.this,
                android.R.layout.simple_list_item_1,
                przepisArrayList
        );
        listViewprzepisy.setAdapter(arrayAdapter);
    }
}