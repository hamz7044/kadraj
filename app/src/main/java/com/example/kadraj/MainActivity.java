package com.example.kadraj;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView[] kategoriler;
    private View[] bolumler;
    private ScrollView scroll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Surfing.kenarBosluk(this);

        scroll = findViewById(R.id.scroll);

        kategoriler = new TextView[]{
                findViewById(R.id.senin_icin),
                findViewById(R.id.temel_bilgiler),
                findViewById(R.id.kompozisyon)
        };
        bolumler = new View[]{
                findViewById(R.id.bolumSenin),
                findViewById(R.id.bolumTemel),
                findViewById(R.id.bolumKompozisyon)
        };

        for (int i = 0; i < kategoriler.length; i++) {
            final int secilen = i;
            kategoriler[i].setOnClickListener(v -> kategoriGoster(secilen));
        }

        // Logo ve Keşfet: ana sayfaya döner
        findViewById(R.id.logo).setOnClickListener(v -> anaSayfa());
        findViewById(R.id.kesfet).setOnClickListener(v -> anaSayfa());

        // Hazır olan ders (Üçte bir kuralı)
        dersBagla(R.id.haftanin_rehberi, true);
        dersBagla(R.id.komp1, true);
        dersBagla(R.id.tumunu_gor, true);

        // Henüz hazır olmayan dersler (ders sayfası açılır, buton pasif görünür)
        dersBagla(R.id.temel_ders1, false);
        dersBagla(R.id.ders1, false);
        dersBagla(R.id.ders2, false);
        dersBagla(R.id.ders3, false);
        dersBagla(R.id.komp2, false);

        // Alt menü
        findViewById(R.id.rehber).setOnClickListener(v -> Surfing.menu(this, LessonActivity.class));
        findViewById(R.id.pratik).setOnClickListener(v -> Surfing.menu(this, TaskActivity.class));
    }

    private void dersBagla(int id, boolean hazir) {
        findViewById(id).setOnClickListener(v -> {
            Intent intent = new Intent(this, LessonActivity.class);
            intent.putExtra("hazir", hazir);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }

    private void kategoriGoster(int secilen) {
        for (int j = 0; j < kategoriler.length; j++) {
            boolean aktif = (j == secilen);

            kategoriler[j].setBackgroundResource(
                    aktif ? R.drawable.bg_kategori_hover : R.drawable.bg_kategori);
            kategoriler[j].setTextColor(getColor(aktif ? R.color.beyaz : R.color.yazi_ana));

            if (aktif) {
                if (bolumler[j].getVisibility() != View.VISIBLE) {
                    bolumler[j].setAlpha(0f);
                    bolumler[j].setVisibility(View.VISIBLE);
                    bolumler[j].animate().alpha(1f).setDuration(250).start();
                }
            } else {
                bolumler[j].setVisibility(View.GONE);
            }
        }
    }

    private void anaSayfa() {
        kategoriGoster(0);
        scroll.smoothScrollTo(0, 0);
    }
}