package com.example.mcgogofree;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.*;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(9,13,20), PANEL = Color.rgb(18,25,36);
    private final int MUTED = Color.rgb(150,164,181), ACCENT = Color.rgb(54,214,197);
    private LinearLayout root, content, nav;
    private SharedPreferences prefs;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("mcgogo_settings", MODE_PRIVATE);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        applyKeepAwake();
        buildShell();
        showPage("MAIN");
    }
    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return t;
    }
    private LinearLayout column() { LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l; }
    private LinearLayout row() { LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.HORIZONTAL); l.setGravity(Gravity.CENTER_VERTICAL); return l; }
    private void pad(View v, int a, int b, int c, int d) { v.setPadding(a,b,c,d); }
    private void buildShell() {
        root = column(); root.setBackgroundColor(BG);
        int inset = prefs.getBoolean("compact", false) ? 10 : 18;
        pad(root, inset, 18, inset, 12);
        LinearLayout header = row();
        TextView logo = text("MC",22,ACCENT,true); logo.setBackground(shape(PANEL,15)); pad(logo,12,10,12,10); header.addView(logo);
        LinearLayout titleBox = column(); pad(titleBox,12,0,0,0);
        titleBox.addView(text("MC GOGO FREE",18,Color.WHITE,true));
        titleBox.addView(text("COMMUNITY EDITION  •  v1.0",10,MUTED,true));
        header.addView(titleBox,new LinearLayout.LayoutParams(0,-2,1)); root.addView(header);
        View line = new View(this); line.setBackgroundColor(Color.rgb(34,45,60));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,1); lp.setMargins(0,18,0,14); root.addView(line,lp);
        ScrollView scroll = new ScrollView(this); content = column(); scroll.addView(content);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        nav = row(); nav.setBackground(shape(PANEL,18)); pad(nav,5,5,5,5);
        root.addView(nav,new LinearLayout.LayoutParams(-1,-2)); setContentView(root);
        for (String tab : new String[]{"MAIN","PLUGIN","INFO","DEVID"}) {
            TextView item=text(tab,11,MUTED,true); item.setGravity(Gravity.CENTER); item.setPadding(4,14,4,14);
            item.setTag(tab); item.setOnClickListener(v -> showPage(tab));
            nav.addView(item,new LinearLayout.LayoutParams(0,-2,1));
        }
    }
    private void card(String title,String subtitle) {
        LinearLayout c=column(); c.setBackground(shape(PANEL,18));
        int p=prefs.getBoolean("compact",false)?11:16; pad(c,p,p-1,p,p-1);
        c.addView(text(title,16,Color.WHITE,true));
        TextView sub=text(subtitle,12,MUTED,false); sub.setPadding(0,7,0,0); c.addView(sub);
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,0,0,12); content.addView(c,lp);
    }
    private void heading(String value) { TextView h=text(value,11,ACCENT,true); h.setPadding(2,8,0,12); content.addView(h); }
    private void actionButton(String label, Runnable action) {
        TextView b=text(label,13,BG,true); b.setGravity(Gravity.CENTER); b.setPadding(14,14,14,14);
        b.setBackground(shape(ACCENT,14)); b.setOnClickListener(v -> {
            if (prefs.getBoolean("vibration",false)) v.performHapticFeedback(android.view.HapticFeedbackConstants.CONTEXT_CLICK);
            action.run();
        });
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,4,0,12); content.addView(b,lp);
    }
    private void toggle(String key,String title,String desc,boolean initial,Runnable changed) {
        LinearLayout c=row(); c.setBackground(shape(PANEL,16)); pad(c,14,12,12,12);
        LinearLayout labels=column(); labels.addView(text(title,14,Color.WHITE,true));
        TextView d=text(desc,11,MUTED,false); d.setPadding(0,4,0,0); labels.addView(d);
        c.addView(labels,new LinearLayout.LayoutParams(0,-2,1));
        Switch sw=new Switch(this); sw.setChecked(prefs.getBoolean(key,initial));
        sw.setOnCheckedChangeListener((button,isChecked)->{
            prefs.edit().putBoolean(key,isChecked).apply();
            if ("keep_awake".equals(key)) applyKeepAwake();
            if (changed!=null) changed.run();
            if (prefs.getBoolean("vibration",false)) button.performHapticFeedback(android.view.HapticFeedbackConstants.CONTEXT_CLICK);
        });
        c.addView(sw); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,0,0,10); content.addView(c,lp);
    }
    private void applyKeepAwake() {
        if (prefs!=null && prefs.getBoolean("keep_awake",false))
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    }
    private String deviceDetails() {
        return "MC GOGO FREE device info\nManufacturer: "+Build.MANUFACTURER+
            "\nModel: "+Build.MODEL+"\nAndroid: "+Build.VERSION.RELEASE+
            "\nSDK: "+Build.VERSION.SDK_INT+"\nApp: com.example.mcgogofree";
    }
    private void showPage(String page) {
        content.removeAllViews();
        for(int i=0;i<nav.getChildCount();i++){
            TextView t=(TextView)nav.getChildAt(i); boolean selected=page.equals(t.getTag());
            t.setTextColor(selected?ACCENT:MUTED);
            t.setBackground(selected?shape(Color.rgb(31,65,68),13):shape(Color.TRANSPARENT,13));
        }
        if(page.equals("MAIN")){
            heading("CONTROL CENTER");
            card("WELCOME TO MC GOGO FREE","Aplikasi pendamping komunitas dengan menu sederhana dan tema gelap.");
            card("STATUS","Aplikasi berjalan normal. Semua menu tersedia gratis tanpa akun, pembayaran, atau langganan.");
            actionButton("OPEN PLUGIN SETTINGS",()->showPage("PLUGIN"));
            card("SAFE MODE","Aplikasi ini hanya mengatur tampilan dan fungsi lokal perangkat. Tidak mengubah data game, tidak memakai injector, dan tidak melewati anti-cheat.");
        } else if(page.equals("PLUGIN")){
            heading("PLUGIN SETTINGS");
            toggle("keep_awake","Keep screen awake","Mencegah layar mati saat aplikasi ini terbuka.",false,null);
            toggle("vibration","Vibration feedback","Getaran sentuh saat mengubah pengaturan.",false,null);
            toggle("compact","Compact interface","Mengurangi jarak antar elemen. Muat ulang halaman untuk menerapkan.",false,()->{
                Toast.makeText(this,"Pengaturan disimpan. Buka kembali tab untuk menerapkan.",Toast.LENGTH_SHORT).show();
            });
            actionButton("RESET ALL SETTINGS",()->{
                prefs.edit().clear().apply(); applyKeepAwake(); buildShell(); showPage("PLUGIN");
                Toast.makeText(this,"Pengaturan dikembalikan.",Toast.LENGTH_SHORT).show();
            });
            card("PLUGIN INFO","Fungsi plugin di sini adalah pengaturan lokal aplikasi. Tidak ada plugin game pihak ketiga atau modifikasi game.");
        } else if(page.equals("INFO")){
            heading("INFORMATION");
            card("MC GOGO FREE","Community Edition • Version 1.0");
            card("ACCESS","Seluruh menu dan pengaturan aplikasi ini gratis. Tidak ada pembelian dalam aplikasi maupun langganan.");
            card("ABOUT","Aplikasi alternatif mandiri yang terinspirasi dari susunan menu referensi. Bukan aplikasi resmi dan tidak berafiliasi dengan pengembang game.");
            card("PRIVACY","Tidak memerlukan akun dan tidak mengirim informasi perangkat ke server.");
        } else {
            heading("DEVICE INFORMATION");
            card("ANDROID",Build.VERSION.RELEASE+" (SDK "+Build.VERSION.SDK_INT+")");
            card("DEVICE",Build.MANUFACTURER+" "+Build.MODEL);
            card("APP ID","com.example.mcgogofree");
            actionButton("COPY DEVICE INFO",()->{
                ClipboardManager cm=(ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
                cm.setPrimaryClip(ClipData.newPlainText("Device info",deviceDetails()));
                Toast.makeText(this,"Informasi perangkat disalin.",Toast.LENGTH_SHORT).show();
            });
            card("PRIVACY","Informasi perangkat hanya ditampilkan atau disalin atas tindakan pengguna. Tidak dikirim ke server.");
        }
    }
}
