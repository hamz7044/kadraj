package com.example.kadraj;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class GuideActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide);
        Surfing.hazirla(this);

        LinearLayout liste = findViewById(R.id.ders_listesi);

        for (int i = 0; i < Lesson.TUMU.length; i++) {
            final int index = i;
            Lesson d = Lesson.TUMU[i];

            View satir = getLayoutInflater().inflate(R.layout.item_ders, liste, false);
            ((TextView) satir.findViewById(R.id.ders_no))
                    .setText(String.format(Locale.US, "%02d", i + 1));
            ((TextView) satir.findViewById(R.id.ders_adi)).setText(d.baslik);
            ((TextView) satir.findViewById(R.id.ders_bilgi)).setText(d.sure);

            satir.setOnClickListener(v -> Surfing.ders(this, index));
            liste.addView(satir);
        }
    }
}
