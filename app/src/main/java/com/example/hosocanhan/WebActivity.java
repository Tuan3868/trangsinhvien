package com.example.hosocanhan;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class WebActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web);

        WebView webView = findViewById(R.id.webView);
        Button btnContinue = findViewById(R.id.btnContinue);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("https://uneti.edu.vn"); // 👉 đổi link trường bạn

        // Chỉ khi bấm nút mới vào MainActivity
        btnContinue.setOnClickListener(v -> {
            Intent intent = new Intent(WebActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // đóng WebActivity để ko quay lại nữa
        });
    }

    @Override
    public void onBackPressed() {
        WebView webView = findViewById(R.id.webView);
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed(); // gọi mặc định
            finishAffinity();      // đóng app
        }
    }

}
