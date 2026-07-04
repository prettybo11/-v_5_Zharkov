package com.example.zharkov_v_5;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CabinetActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cabinet);

        // Приветствие с зелёным "User"
        TextView tvGreeting = findViewById(R.id.tvGreeting);
        String greetingText = "Привет, User!";
        SpannableString spannable = new SpannableString(greetingText);
        int start = greetingText.indexOf("User");
        int end = start + "User".length();
        spannable.setSpan(
                new ForegroundColorSpan(Color.parseColor("#4CAF50")),
                start, end,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        tvGreeting.setText(spannable);

        // Дедлайн — "22 декабря, в 11:20" зелёным
        TextView tvDeadline = findViewById(R.id.tvDeadline);
        String deadlineText = "Оплатите до 22 декабря, в 11:20";
        SpannableString deadlineSpan = new SpannableString(deadlineText);
        int dStart = deadlineText.indexOf("22 декабря, в 11:20");
        int dEnd = dStart + "22 декабря, в 11:20".length();
        deadlineSpan.setSpan(
                new ForegroundColorSpan(Color.parseColor("#4CAF50")),
                dStart, dEnd,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        tvDeadline.setText(deadlineSpan);

        // Кнопка назад
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Кнопка оплаты (пока просто заглушка)
        Button btnPay = findViewById(R.id.btnPay);
        btnPay.setOnClickListener(v -> {
            // TODO: открыть браузер или 3-й экран
        });
    }
}
