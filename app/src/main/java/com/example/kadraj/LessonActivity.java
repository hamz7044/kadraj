package com.example.kadraj;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LessonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);
        Surfing.hazirla(this);

        boolean hazir = getIntent().getBooleanExtra("hazir", true);

        View buton = findViewById(R.id.okumaya_basla);

        if (hazir) {
            buton.setOnClickListener(v -> Surfing.ac(this, LessonContent1Activity.class));
        } else {
            // Ders hazır değil: buton beyaz ve gri görünür
            TextView yazi = findViewById(R.id.okumaya_basla_yazi);
            ImageView ok = findViewById(R.id.okumaya_basla_ok);
            int gri = getColor(R.color.pasif_yazi);

            buton.setBackgroundResource(R.drawable.bg_buton_pasif);
            yazi.setTextColor(gri);
            ok.setImageTintList(ColorStateList.valueOf(gri));

            buton.setOnClickListener(v ->
                    Toast.makeText(this, "Bu ders yakında eklenecek", Toast.LENGTH_SHORT).show());
        }
    }
}