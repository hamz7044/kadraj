package com.example.kadraj;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class LessonDoneActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson_done);
        Surfing.hazirla(this);

        findViewById(R.id.tekrar_oku).setOnClickListener(v ->
                Surfing.menu(this, LessonContent1Activity.class));

        findViewById(R.id.ders_rehberine_don).setOnClickListener(v ->
                Surfing.menu(this, LessonActivity.class));
    }
}