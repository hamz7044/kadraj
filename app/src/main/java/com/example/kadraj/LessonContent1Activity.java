package com.example.kadraj;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class LessonContent1Activity extends AppCompatActivity {

    private ProgressBar ilerleme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson_content1);
        Surfing.hazirla(this);

        ilerleme = findViewById(R.id.ilerleme);

        findViewById(R.id.ileri).setOnClickListener(v -> {
            v.setEnabled(false); // animasyon sırasında tekrar basılmasın

            ObjectAnimator anim = ObjectAnimator.ofInt(ilerleme, "progress", ilerleme.getProgress(), 100);
            anim.setDuration(600);
            anim.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    v.setEnabled(true);
                    Surfing.ileri(LessonContent1Activity.this, LessonContent2Activity.class);
                }
            });
            anim.start();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        ilerleme.setProgress(50); // geri dönülünce çubuk yine yarıda başlasın
    }
}