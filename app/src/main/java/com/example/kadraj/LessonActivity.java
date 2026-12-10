package com.example.kadraj;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LessonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);
        Surfing.hazirla(this);

        int index = getIntent().getIntExtra("ders", 0);
        if (index < 0 || index >= Lesson.TUMU.length) {
            index = 0;
        }
        Lesson d = Lesson.TUMU[index];

        ((TextView) findViewById(R.id.ders_kategori)).setText(d.kategori);
        ((TextView) findViewById(R.id.ders_baslik)).setText(d.baslik);
        ((TextView) findViewById(R.id.ders_sure)).setText(d.sure);
        ((ImageView) findViewById(R.id.ders_gorsel)).setImageResource(d.gorsel);
        ((TextView) findViewById(R.id.ders_gorsel_aciklama)).setText(d.gorselAciklama);
        ((TextView) findViewById(R.id.ders_alt_baslik)).setText(d.altBaslik);
        ((TextView) findViewById(R.id.ders_paragraf)).setText(d.paragraf);
        ((TextView) findViewById(R.id.ders_ipucu)).setText(d.ipucu);

        View buton = findViewById(R.id.okumaya_basla);
        View yakinda = findViewById(R.id.yakinda_kart);

        if (d.hazir) {
            buton.setVisibility(View.VISIBLE);
            yakinda.setVisibility(View.GONE);
            buton.setOnClickListener(v -> Surfing.ileri(this, LessonContent1Activity.class));
        } else {
            // Okuma sayfası hazır değil: buton yerine "Yakında" kutusu görünür
            buton.setVisibility(View.GONE);
            yakinda.setVisibility(View.VISIBLE);
        }
    }
}