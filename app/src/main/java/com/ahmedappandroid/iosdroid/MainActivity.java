package com.ahmedappandroid.iosdroid;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout root;
    int mode = 18;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(17,38,77));
        getWindow().setNavigationBarColor(Color.rgb(12,22,44));
        showHome();
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius); return d;
    }
    TextView label(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }
    void showHome() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20,16,20,16);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{0xFF102B59,0xFF397BC0,0xFF9CC9EE}));
        setContentView(root);

        TextView status = label("9:41                                      ● ● ●",13,Color.WHITE);
        root.addView(status);
        TextView brand = label("  IosDroid",30,Color.WHITE);
        brand.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        root.addView(brand);
        root.addView(label("A fresh iOS-inspired home for Android",14,0xFFEAF4FF));

        TextView cat = label("🐱",64,Color.WHITE);
        cat.setPadding(0,18,0,4);
        root.addView(cat);
        TextView welcome = label("MEOW! Welcome home.",20,Color.WHITE);
        welcome.setTypeface(null,Typeface.BOLD);
        root.addView(welcome);
        root.addView(label("Your little cat is ready to explore.",13,0xFFEAF4FF));

        Space top = new Space(this);
        root.addView(top,new LinearLayout.LayoutParams(1,0,1));

        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(14,14,14,14);
        panel.setBackground(shape(0xCCFFFFFF,28));
        root.addView(panel,new LinearLayout.LayoutParams(-1,-2));

        TextView apps = label("YOUR APPS",12,0xFF52647A);
        apps.setTypeface(null,Typeface.BOLD);
        panel.addView(apps);
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        panel.addView(row);
        addApp(row,"📷","Photos");
        addApp(row,"🎵","Music");
        addApp(row,"⚙️","Settings");

        Space bottom = new Space(this);
        root.addView(bottom,new LinearLayout.LayoutParams(1,0,1));
        Button style = new Button(this);
        style.setText("Customize appearance");
        style.setAllCaps(false);
        style.setTextColor(Color.WHITE);
        style.setBackground(shape(0xFF1769D2,48));
        root.addView(style,new LinearLayout.LayoutParams(-1,54));
        style.setOnClickListener(v -> chooseStyle());
        root.addView(label("iOS-inspired design • Android app • v0.2.0",11,Color.WHITE));
    }

    void addApp(LinearLayout row,String emoji,String name) {
        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setGravity(Gravity.CENTER);
        tile.setPadding(8,14,8,10);
        row.addView(tile,new LinearLayout.LayoutParams(0,-2,1));
        tile.addView(label(emoji,30,0xFF15243A));
        tile.addView(label(name,12,0xFF24364D));
        tile.setOnClickListener(v -> {
            if(name.equals("Settings")) chooseStyle();
            else Toast.makeText(this,name+" demo",Toast.LENGTH_SHORT).show();
        });
    }

    void chooseStyle() {
        String[] styles={"iOS 6 inspired","iOS 18 inspired","iOS 27 concept"};
        new AlertDialog.Builder(this).setTitle("Choose your look")
            .setItems(styles,(d,w)->{
                mode = w==0?6:(w==1?18:27);
                int[] colors={0xFF345F91,0xFF1769D2,0xFF6557A5};
                root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                    new int[]{colors[w],0xFF9CC9EE}));
                Toast.makeText(this,"iOS "+mode+" inspired style selected",Toast.LENGTH_SHORT).show();
            }).show();
    }
}
