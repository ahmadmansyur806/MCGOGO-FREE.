package com.example.mcgogofree;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.TextWatcher;
import android.text.Editable;

public class MainActivity extends Activity {

    int BG = Color.rgb(9,13,20);
    int PANEL = Color.rgb(18,25,36);
    int ACCENT = Color.rgb(54,214,197);
    int MUTED = Color.rgb(150,164,181);

    LinearLayout root, content;
    EditText search;

    String[][] heroes = {
        {"Angela","1","Dawnbringer, Scavenger"},
        {"Cici","1","Starbelle, Weapons Master"},
        {"Grock","1","Titan, Defender"},
        {"Jawhead","1","SPECTRE, Bruiser"},
        {"Leo","1","Frostrider, Swiftblade"},
        {"Uranus","1","Mistbender, Dauntless"},
        {"Vale","1","Echomancer, Mage"},
        {"Wendy","1","FAIRY TAIL, Deadeye"},
        {"Harley","2","Echomancer, Phasewarper"},
        {"Helcurt","2","Titan, Scavenger"},
        {"Hylos","2","Shadeweaver, Defender"},
        {"Irithel","2","Frostrider, Deadeye"},
        {"Juvia","2","FAIRY TAIL, Stargazer"},
        {"Lapu-Lapu","2","Dawnbringer, Dauntless"},
        {"Masha","2","Dragonslayer, Bruiser"},
        {"Miya","2","Starbelle, Deadeye"},
        {"Selena","2","Echomancer, Stargazer"},
        {"Yi Sun-shin","2","SPECTRE, Swiftblade"},
        {"Zhuxin","2","Starbelle, Mage"},
        {"Aldous","3","Mistbender, Bruiser"},
        {"Barbiel","3","Frostrider, Defender"},
        {"Bruno","3","Titan, Deadeye"},
        {"Edith","3","Starbelle, Defender"},
        {"Erza","3","FAIRY TAIL, Weapons Master"},
        {"Hilda","3","SPECTRE, Dauntless"},
        {"Johnson","3","Echomancer, Dauntless"},
        {"Kadita","3","Shadeweaver, Mage"},
        {"Karina","3","Dawnbringer, Swiftblade"},
        {"Kupa","3","Frostrider, Bruiser"},
        {"Mathilda","3","SPECTRE, Stargazer"},
        {"Valir","3","Dragonslayer, Stargazer"},
        {"Argus","4","Titan, Weapons Master"},
        {"Atlas","4","SPECTRE, Defender"},
        {"Eudora","4","Dawnbringer, Stargazer"},
        {"Gray","4","FAIRY TAIL, Swiftblade"},
        {"Kimmy","4","Dragonslayer, Deadeye"},
        {"Leomord","4","Frostrider, Weapons Master"},
        {"Ling","4","Dragonslayer, Swiftblade"},
        {"Lolita","4","Starbelle, Dauntless"},
        {"Lucy","4","FAIRY TAIL, Mage"},
        {"Pharsa","4","Titan, Mage"},
        {"Sora","4","Echomancer, Scavenger"},
        {"Yu Zhong","4","Dawnbringer, Bruiser"},
        {"Balmond","5","Titan, Dauntless"},
        {"Bane","5","Chrono Wanderer, Defender"},
        {"Fanny","5","Starbelle, Swiftblade"},
        {"Gatotkaca","5","Chrono Wanderer, Bruiser"},
        {"Melissa","5","Shadeweaver, Deadeye"},
        {"Moskov","5","Chrono Wanderer, Deadeye"},
        {"Nana","5","Mistbender, Stargazer"},
        {"Natsu","5","FAIRY TAIL, Bruiser"},
        {"Popol","5","Frostrider, Phasewarper"},
        {"Terizla","5","Dawnbringer, Defender"},
        {"Thamuz","5","Echomancer, Weapons Master"},
        {"Valentina","5","SPECTRE, Mage"},
        {"Alpha","7","SPECTRE"}
    };

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(16,20,16,12);
        root.setBackgroundColor(BG);

        TextView title = label("MC GOGO FREE v4.0",24,ACCENT);
        root.addView(title);

        TextView sub = label(
            "HERO DATABASE • STRATEGY CENTER",
            11,MUTED
        );
        root.addView(sub);

        content = new LinearLayout(this);
        content.setOrientation(1);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(content);

        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        LinearLayout nav = new LinearLayout(this);
        nav.setBackground(shape(PANEL));

        String[] tabs = {"MAIN","HERO","COMPOSITION"};

        for(String tab:tabs) {
            TextView btn = label(tab,11,ACCENT);
            btn.setGravity(Gravity.CENTER);
            btn.setPadding(5,18,5,18);

            btn.setOnClickListener(v -> {
                if(tab.equals("MAIN")) showMain();
                if(tab.equals("HERO")) showHeroes();
                if(tab.equals("COMPOSITION")) showCompositions();
            });

            nav.addView(btn,new LinearLayout.LayoutParams(0,-2,1));
        }

        root.addView(nav);
        setContentView(root);

        showMain();
    }

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(18);
        return d;
    }

    TextView label(String s,int size,int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(null,Typeface.BOLD);
        return t;
    }

    void card(String title,String description) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(1);
        c.setBackground(shape(PANEL));
        c.setPadding(16,16,16,16);

        c.addView(label(title,16,ACCENT));

        TextView desc = new TextView(this);
        desc.setText(description);
        desc.setTextColor(Color.WHITE);
        desc.setTextSize(13);
        desc.setPadding(0,8,0,0);
        c.addView(desc);

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1,-2);
        lp.setMargins(0,0,0,12);

        content.addView(c,lp);
    }

    void showMain() {
        content.removeAllViews();

        card("WELCOME",
            "Selamat datang di MC GOGO FREE v4.0.");

        card("HERO DATABASE",
            "Cari 56 hero Season 8 berdasarkan nama dan sinergi.");

        card("TEAM COMPOSITION",
            "Pelajari rekomendasi komposisi dan strategi pertandingan.");

        card("VERSION",
            "Community Edition v4.0 • Offline");
    }

    void showHeroes() {
        content.removeAllViews();

        TextView heading = label("HERO SEARCH",20,ACCENT);
        content.addView(heading);

        search = new EditText(this);
        search.setSingleLine(true);
        search.setHint("Cari nama hero atau sinergi...");
        search.setHintTextColor(MUTED);
        search.setTextColor(Color.WHITE);
        search.setPadding(14,12,14,12);
        search.setBackground(shape(PANEL));

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1,-2);
        lp.setMargins(0,15,0,15);
        content.addView(search,lp);

        LinearLayout results = new LinearLayout(this);
        results.setOrientation(1);
        content.addView(results);

        Runnable update = () -> {
            results.removeAllViews();

            String query = search.getText().toString()
                .toLowerCase().trim();

            for(String[] hero:heroes) {

                String data = (hero[0]+" "+hero[1]+" "+hero[2])
                    .toLowerCase();

                if(data.contains(query)) {

                    LinearLayout c = new LinearLayout(this);
                    c.setOrientation(1);
                    c.setBackground(shape(PANEL));
                    c.setPadding(14,14,14,14);

                    c.addView(label(hero[0],17,ACCENT));

                    TextView info = new TextView(this);
                    info.setText(
                        hero[1]+" Gold\n"+hero[2]
                    );
                    info.setTextColor(Color.WHITE);
                    info.setTextSize(13);
                    info.setPadding(0,6,0,0);

                    c.addView(info);

                    LinearLayout.LayoutParams p =
                        new LinearLayout.LayoutParams(-1,-2);
                    p.setMargins(0,0,0,9);

                    results.addView(c,p);
                }
            }

            if(results.getChildCount()==0) {
                TextView empty = label(
                    "Hero tidak ditemukan.",
                    14,MUTED
                );
                results.addView(empty);
            }
        };

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(
                CharSequence s,int start,int count,int after) {}

            public void onTextChanged(
                CharSequence s,int start,int before,int count) {
                update.run();
            }

            public void afterTextChanged(Editable e) {}
        });

        update.run();
    }

    void showCompositions() {
        content.removeAllViews();

        content.addView(label(
            "TEAM COMPOSITION",
            20,ACCENT
        ));

        card("1. SPECTRE MAGE",
            "Carry: Valentina\n\n"+
            "Hero pendukung:\n"+
            "Alpha, Atlas, Mathilda, Hilda,\n"+
            "Yi Sun-shin, Lucy, Pharsa, Nana.\n\n"+
            "Fokus pada sinergi SPECTRE dan Mage.");

        card("2. BRUISER POPOL KUPA",
            "Carry: Popol dan Kupa\n\n"+
            "Hero pendukung:\n"+
            "Yu Zhong, Masha, Aldous,\n"+
            "Jawhead dan Natsu.\n\n"+
            "Fokus pada sinergi Bruiser.");

        card("STRATEGY NOTE",
            "Komposisi merupakan rekomendasi awal. "+
            "Sesuaikan hero dengan hasil shop, "+
            "level, item dan kondisi lawan.");

    }
            }
