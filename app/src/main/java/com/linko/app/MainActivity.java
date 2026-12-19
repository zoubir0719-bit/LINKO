package com.linko.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout main;
    TextView content;

    int red = Color.rgb(235, 35, 55);
    int black = Color.rgb(15, 15, 15);
    int white = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    void showHome() {
        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setBackgroundColor(black);

        TextView title = new TextView(this);
        title.setText("LINKO");
        title.setTextColor(red);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 25, 10, 25);
        title.setTypeface(null, 1);
        main.addView(title);

        content = new TextView(this);
        content.setText("مرحباً بك في LINKO\n\nتواصل مع الأشخاص بسهولة");
        content.setTextColor(white);
        content.setTextSize(19);
        content.setGravity(Gravity.CENTER);
        main.addView(content,
            new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout nav = new LinearLayout(this);
        nav.setBackgroundColor(Color.rgb(25, 25, 25));
        nav.setGravity(Gravity.CENTER);

        String[] names = {
            "الرئيسية", "بحث", "الرسائل", "الملف الشخصي"
        };

        for (String name : names) {
            Button btn = new Button(this);
            btn.setText(name);
            btn.setTextColor(white);
            btn.setTextSize(10);
            btn.setAllCaps(false);
            btn.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                    Color.rgb(25, 25, 25)
                )
            );

            btn.setOnClickListener(v -> {
                content.setText(name);
            });

            nav.addView(btn,
                new LinearLayout.LayoutParams(0, 65, 1));
        }

        main.addView(nav);
        setContentView(main);
    }
}
