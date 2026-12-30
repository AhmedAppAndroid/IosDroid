package com.ahmedappandroid.iosdroid;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout root, content;
    int mode = 18;
    int blue = Color.rgb(0,122,255);

    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(20,35,65));
        getWindow().setNavigationBarColor(Color.BLACK);
        showHome();
    }

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius); return d;
    }
    TextView text(String s, int size, int color) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(color); t.setGravity(Gravity.CENTER); return t;
    }
    void showHome() {
        root = new LinearLayout(this); root.setOrientation(1);
        root.setPadding(20,28,20,16);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(20,45,90),Color.rgb(100,160,220)}));
        setContentView(root);
        TextView status = text("9:41                                      ● ● ●",14,Color.WHITE);
        root.addView(status);
        TextView title = text("IosDroid",30,Color.WHITE); title.setTypeface(null,Typeface.BOLD);
        root.addView(title);
        root.addView(text("An iOS-inspired Android experience",14,Color.WHITE));
        Space sp = new Space(this); root.addView(sp,new LinearLayout.LayoutParams(1,0,1));
        content = new LinearLayout(this); content.setOrientation(1);
        content.setPadding(12,18,12,18); content.setBackground(bg(0x55FFFFFF,28));
        root.addView(content,new LinearLayout.LayoutParams(-1,-2));
        addApp("Photos","🌄"); addApp("Music","♫"); addApp("Settings","⚙");
        Space sp2 = new Space(this); root.addView(sp2,new LinearLayout.LayoutParams(1,0,1));
        LinearLayout dock = new LinearLayout(this); dock.setGravity(Gravity.CENTER);
        dock.setPadding(8,12,8,12); dock.setBackground(bg(0x66FFFFFF,32));
        root.addView(dock);
        Button settings = new Button(this); settings.setText("Choose iOS style");
        settings.setOnClickListener(v -> chooseStyle()); dock.addView(settings);
        root.addView(text("IosDroid is a theme/demo, not Apple iOS.",12,Color.WHITE));
    }
    void addApp(String name,String emoji) {
        Button b = new Button(this); b.setText(emoji+"   "+name);
        b.setAllCaps(false); b.setTextSize(17);
        content.addView(b,new LinearLayout.LayoutParams(-1,-2));
        b.setOnClickListener(v -> {
            if(name.equals("Settings")) chooseStyle();
            else Toast.makeText(this,name+" demo",Toast.LENGTH_SHORT).show();
        });
    }
    void chooseStyle() {
        String[] styles={"iOS 6 inspired","iOS 18 inspired","iOS 27 concept"};
        new AlertDialog.Builder(this).setTitle("Choose appearance")
            .setItems(styles,(d,w)->{
                mode = w==0?6:(w==1?18:27);
                int color = mode==6?Color.rgb(45,100,160):(mode==18?Color.rgb(0,122,255):Color.rgb(90,90,110));
                root.setBackgroundColor(color);
                Toast.makeText(this,"Switched to iOS "+mode+" inspired style",Toast.LENGTH_SHORT).show();
            }).show();
    }
}
