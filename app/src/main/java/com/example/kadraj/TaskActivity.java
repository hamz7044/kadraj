package com.example.kadraj;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TaskActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task);
        Surfing.hazirla(this);

        findViewById(R.id.fotograf_ekle).setOnClickListener(v ->
                Toast.makeText(this, "Fotoğraf ekleme yakında", Toast.LENGTH_SHORT).show());
    }
}