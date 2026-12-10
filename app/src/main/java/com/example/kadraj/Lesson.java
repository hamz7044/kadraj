package com.example.kadraj;

public class Lesson {

    public final String kategori, baslik, sure, gorselAciklama, altBaslik, paragraf, ipucu;
    public final int gorsel;
    public final boolean hazir; // okuma sayfaları hazır mı

    public Lesson(String kategori, String baslik, String sure, int gorsel, String gorselAciklama,
                  String altBaslik, String paragraf, String ipucu, boolean hazir) {
        this.kategori = kategori;
        this.baslik = baslik;
        this.sure = sure;
        this.gorsel = gorsel;
        this.gorselAciklama = gorselAciklama;
        this.altBaslik = altBaslik;
        this.paragraf = paragraf;
        this.ipucu = ipucu;
        this.hazir = hazir;
    }

    public static final Lesson[] TUMU = {
            new Lesson("TEMEL BİLGİLER", "Pozlamayı anla", "6 dk okuma · Başlangıç",
                    R.drawable.pozlamayi_anla, "Doğru pozlama detayı korur.",
                    "Parlaklığı kontrol et.",
                    "Pozlama görüntünün ne kadar aydınlık ya da karanlık olacağını belirler. Çok aydınlıkta parlak bölgelerdeki detay kaybolur, çok karanlıkta gölgeler boğulur.",
                    "Ekrandaki parlaklık kaydırıcısıyla pozlamayı ince ayarla.", false),

            new Lesson("TEMEL BİLGİLER", "Işığı tanı", "5 dk okuma · Başlangıç",
                    R.drawable.isigi_tani, "Altın saat ışığı sıcak ve yumuşaktır.",
                    "Işığın yönüne bak.",
                    "Işığın yönü ve sertliği karenin havasını belirler. Yandan gelen ışık doku ve derinlik verir, öğle güneşi ise sert gölgeler yaratır.",
                    "Gün doğumundan sonraki ilk saat ve gün batımından önceki son saat idealdir.", false),

            new Lesson("TEMEL BİLGİLER", "Netliği kontrol et", "5 dk okuma · Başlangıç",
                    R.drawable.netligi_kontrol, "Odak konunun üzerinde olmalı.",
                    "Odağı konuya sabitle.",
                    "Netlik için önce odak noktasını konuya yerleştir. Hareketli konularda hızlı enstantane, düşük ışıkta sabit bir duruş ya da tripod kullan.",
                    "Ekranda konuya dokunarak odak noktasını sen seç.", false),

            new Lesson("TEMEL BİLGİLER", "Pozlama üçgeni", "8 dk okuma · Başlangıç",
                    R.drawable.pozlama_ucgeni, "Diyafram, enstantane ve ISO birlikte çalışır.",
                    "Üç ayarı dengede tut.",
                    "Diyafram objektifin açıklığını, enstantane ışığın sensöre ulaşma süresini, ISO ise sensörün ışığa duyarlılığını belirler. Birini değiştirdiğinde pozlamayı korumak için diğerlerini ayarlaman gerekir.",
                    "Önce diyaframı seç, sonra enstantaneyi ayarla, ISO'yu en sona bırak.", false),

            new Lesson("KOMPOZİSYON", "Üçte bir kuralı", "4 dk okuma · Başlangıç",
                    R.drawable.ucte_bir_kurali, "Konuyu kesişim noktalarına yerleştir.",
                    "Merkezden biraz uzaklaş.",
                    "Kadrajı iki yatay, iki dikey çizgiyle böl. Ana konuyu çizgilerin üzerine ya da kesişimlerine taşı.",
                    "Telefonunda ızgarayı açarak başla.", true),

            new Lesson("KOMPOZİSYON", "Yönlendirici çizgiler", "5 dk okuma · Başlangıç",
                    R.drawable.yonlendirici_cizgiler, "Çizgiler bakışı konuya taşır.",
                    "Bakışı çizgilerle yönlendir.",
                    "Yol, çit ya da nehir gibi çizgiler izleyicinin gözünü karenin içine alır ve ana konuya götürür. Çizgileri kadrajın köşesinden başlatmak derinlik katar.",
                    "Alçaktan çekerek çizgileri daha belirgin yap.", false)
    };
}