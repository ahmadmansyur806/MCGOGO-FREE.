package com.example.mcgogofree;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    int BG = Color.rgb(9,13,20);
    int PANEL = Color.rgb(18,25,36);
    int ACCENT = Color.rgb(54,214,197);
    int MUTED = Color.rgb(150,164,181);

    LinearLayout root, content, nav;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        buildApp();
        showMain();
    }

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(18);
        return d;
    }

    TextView label(String s, int size, int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(1);
        return l;
    }

    void buildApp() {
        root = column();
        root.setPadding(16,20,16,12);
        root.setBackgroundColor(BG);

        TextView title = label("MC GOGO FREE",23,ACCENT);
        root.addView(title);

        TextView version = label("COMMUNITY GUIDE • VERSION 3.0",11,MUTED);
        root.addView(version);

        ScrollView scroll = new ScrollView(this);
        content = column();
        content.setPadding(0,20,0,15);
        scroll.addView(content);

        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        nav = new LinearLayout(this);
        nav.setBackground(shape(PANEL));
        nav.setPadding(5,10,5,10);

        String[] tabs = {"MAIN","INFO"};

        for(String tab:tabs) {
            TextView b = label(tab,13,ACCENT);
            b.setGravity(Gravity.CENTER);
            b.setPadding(20,10,20,10);
            b.setOnClickListener(v -> {
                if(tab.equals("MAIN")) showMain();
                else showInfo();
            });
            nav.addView(b,new LinearLayout.LayoutParams(0,-2,1));
        }

        root.addView(nav);
        setContentView(root);
    }

    void addCard(String title,String description,Runnable click) {
        LinearLayout card = column();
        card.setBackground(shape(PANEL));
        card.setPadding(16,16,16,16);

        TextView name = label(title,16,ACCENT);
        card.addView(name);

        TextView desc = new TextView(this);
        desc.setText(description);
        desc.setTextColor(Color.WHITE);
        desc.setTextSize(13);
        desc.setPadding(0,8,0,0);
        card.addView(desc);

        card.setOnClickListener(v -> click.run());

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1,-2);
        lp.setMargins(0,0,0,12);

        content.addView(card,lp);
    }

    void showGuide(String title,String description) {
        content.removeAllViews();

        TextView back = label("← KEMBALI",14,ACCENT);
        back.setPadding(0,10,0,20);
        back.setOnClickListener(v -> showMain());
        content.addView(back);

        addCard(title,description,()->{});
    }

    void showMain() {
        content.removeAllViews();

        addCard("WELCOME",
            "Selamat datang di MC GOGO FREE v3.0. Aplikasi panduan strategi Magic Chess GoGo.",
            () -> {});

        addCard("1. META GUIDE",
            "Panduan memilih komposisi hero, menentukan strategi utama dan menyesuaikan pilihan dengan kondisi pertandingan.",
            () -> showGuide("META GUIDE",
                "1. Tentukan komposisi utama.\n\n2. Siapkan komposisi cadangan.\n\n3. Sesuaikan pilihan dengan unit yang tersedia.\n\n4. Evaluasi kekuatan tim setiap ronde."));

        addCard("2. SYNERGY GUIDE",
            "Pelajari kombinasi sinergi dan susunan unit pendukung.",
            () -> showGuide("SYNERGY GUIDE",
                "1. Tentukan sinergi inti.\n\n2. Periksa jumlah unit yang dibutuhkan.\n\n3. Tambahkan sinergi pendukung.\n\n4. Hindari komposisi yang terlalu menyebar."));

        addCard("3. ITEM GUIDE",
            "Pelajari pembagian item untuk hero damage, tank dan pendukung.",
            () -> showGuide("ITEM GUIDE",
                "1. Item damage untuk carry.\n\n2. Item pertahanan untuk tank.\n\n3. Sesuaikan item dengan kemampuan hero.\n\n4. Perhatikan komposisi lawan."));

        addCard("4. POSITIONING",
            "Pelajari penempatan hero dan perlindungan carry.",
            () -> showGuide("POSITIONING",
                "1. Tank di garis depan.\n\n2. Carry di posisi aman.\n\n3. Beri jarak jika menghadapi serangan area.\n\n4. Amati formasi lawan."));

        addCard("5. COUNTER GUIDE",
            "Pelajari cara menghadapi komposisi dan ancaman lawan.",
            () -> showGuide("COUNTER GUIDE",
                "1. Kenali sumber damage lawan.\n\n2. Sesuaikan pertahanan.\n\n3. Lindungi hero utama.\n\n4. Ubah formasi berdasarkan hasil ronde."));

        addCard("6. WIN STRATEGY",
            "Panduan strategi dari awal hingga akhir pertandingan.",
            () -> showGuide("WIN STRATEGY",
                "EARLY GAME\nBangun susunan unit terkuat.\n\nMID GAME\nTentukan komposisi dan kelola gold.\n\nLATE GAME\nPerkuat hero utama dan sesuaikan posisi.\n\nTidak ada strategi yang menjamin kemenangan 100%."));

        addCard("APPLICATION STATUS",
            "Semua panduan tersedia secara offline. Tidak menggunakan injector atau mengubah sistem game.",
            () -> {});
    }

    void showInfo() {
        content.removeAllViews();

        addCard("ABOUT",
            "MC GOGO FREE v3.0\nCommunity Strategy Guide.",
            () -> {});

        addCard("VERSION",
            "Version 3.0\nAndroid Community Edition.",
            () -> {});

        addCard("PRIVACY",
            "Aplikasi tidak membutuhkan akun dan tidak mengirim data perangkat ke server.",
            () -> {});
    }
}
