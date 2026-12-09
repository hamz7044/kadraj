package com.example.kadraj;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Surfing {

    // Normal geçiş: yeni ekranı üstüne açar (geri tuşu bir önceki ekrana döner)
    public static void ac(Activity a, Class<?> hedef) {
        a.startActivity(new Intent(a, hedef));
        a.overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    // Menü geçişi: hedef ekran zaten açıksa ona döner, üstündekileri kapatır
    public static void menu(Activity a, Class<?> hedef) {
        Intent intent = new Intent(a, hedef);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        a.startActivity(intent);
        a.overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    // Durum çubuğu ve alt çubuk boşlukları
    public static void kenarBosluk(Activity a) {
        ViewCompat.setOnApplyWindowInsetsListener(a.findViewById(R.id.main), (v, insets) -> {
            Insets s = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(s.left, s.top, s.right, s.bottom);
            return insets;
        });
    }

    // Geri oku + alt menü (Keşfet, Rehber, Pratik)
    public static void hazirla(Activity a) {
        kenarBosluk(a);

        View geri = a.findViewById(R.id.geri);
        if (geri != null) {
            geri.setOnClickListener(v -> a.finish());
        }

        a.findViewById(R.id.kesfet).setOnClickListener(v -> menu(a, MainActivity.class));
        a.findViewById(R.id.rehber).setOnClickListener(v -> menu(a, LessonActivity.class));
        a.findViewById(R.id.pratik).setOnClickListener(v -> menu(a, TaskActivity.class));
    }
}