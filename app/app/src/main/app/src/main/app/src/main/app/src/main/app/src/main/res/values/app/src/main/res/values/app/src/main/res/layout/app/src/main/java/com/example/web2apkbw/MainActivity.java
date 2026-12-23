package com.example.web2apkbw;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private EditText inputBox;
    private LinearLayout controlPanel;
    private Button btnShowPanel;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        inputBox = findViewById(R.id.inputBox);
        controlPanel = findViewById(R.id.controlPanel);
        btnShowPanel = findViewById(R.id.btnShowPanel);
        Button btnLoad = findViewById(R.id.btnLoad);
        Button btnTogglePanel = findViewById(R.id.btnTogglePanel);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        webView.setWebViewClient(new WebViewClient());

        String defaultHtml = "<html><body style='background:#000;color:#fff;font-family:sans-serif;text-align:center;padding-top:40%;'>" +
                "<h2>MODE SIAP</h2><p style='color:#aaa;'>Masukkan URL atau kode HTML di atas.</p></body></html>";
        webView.loadDataWithBaseURL(null, defaultHtml, "text/html", "UTF-8", null);

        btnLoad.setOnClickListener(v -> {
            String input = inputBox.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Input tidak boleh kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            if (input.startsWith("<") || input.contains("<html") || input.contains("<body") || input.contains("<div")) {
                webView.loadDataWithBaseURL(null, input, "text/html", "UTF-8", null);
            } else {
                if (!input.startsWith("http://") && !input.startsWith("https://")) {
                    input = "https://" + input;
                }
                webView.loadUrl(input);
            }
        });

        btnTogglePanel.setOnClickListener(v -> {
            controlPanel.setVisibility(View.GONE);
            btnShowPanel.setVisibility(View.VISIBLE);
        });

        btnShowPanel.setOnClickListener(v -> {
            controlPanel.setVisibility(View.VISIBLE);
            btnShowPanel.setVisibility(View.GONE);
        });
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
