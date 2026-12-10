package com.example.kadraj;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class LessonContent2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson_content2);
        Surfing.hazirla(this);

        findViewById(R.id.ileri).setOnClickListener(v ->
                Surfing.ileri(this, LessonDoneActivity.class));
    }
}