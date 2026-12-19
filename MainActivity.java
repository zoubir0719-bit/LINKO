package com.linko.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    private TextView contentText;
    private Button homeButton, searchButton, messagesButton, profileButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        contentText = findViewById(R.id.contentText);
        homeButton = findViewById(R.id.homeButton);
        searchButton = findViewById(R.id.searchButton);
        messagesButton = findViewById(R.id.messagesButton);
        profileButton = findViewById(R.id.profileButton);

        homeButton.setOnClickListener(v -> showSection("الرئيسية",
                "مرحباً بك في LINKO\n\nتواصل مع الأشخاص بسهولة."));
        searchButton.setOnClickListener(v -> showSection("بحث",
                "ابحث عن الأشخاص في LINKO."));
        messagesButton.setOnClickListener(v -> showSection("الرسائل",
                "ستظهر محادثاتك هنا."));
        profileButton.setOnClickListener(v -> showSection("حسابي",
                "ملفك الشخصي سيظهر هنا."));

        showSection("الرئيسية", "مرحباً بك في LINKO\n\nتواصل مع الأشخاص بسهولة.");
    }

    private void showSection(String title, String message) {
        contentText.setText(title + "\n\n" + message);
    }
}
