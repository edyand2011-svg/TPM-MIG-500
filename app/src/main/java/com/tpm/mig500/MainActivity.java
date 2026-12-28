
package com.tpm.mig500;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends Activity {

    private WebView webView;

    private final String ADMIN_URL =
    "https://script.google.com/macros/s/AKfycbzcBRojlFhlmrkmAKVYCIe0OJ6ziTwdG8jfCzJE347MNu7BJgAC4VlyKUcnzI5SeuQFdA/exec";

    private final String TEKNISI_URL =
    "https://script.google.com/macros/s/AKfycbzXn3A-1IheLif3LuaRJP2aIfeZQYqGfuFL25SQmE7yP4Y9c56_lY7sARyNQcl06ZsByA/exec";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        tampilMenu();
    }

    private void tampilMenu() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(241,245,249));

        TextView judul = new TextView(this);
        judul.setText("TPM MIG 500");
        judul.setTextSize(28);
        judul.setTypeface(null, Typeface.BOLD);
        judul.setTextColor(Color.BLACK);
        judul.setGravity(Gravity.CENTER);
        layout.addView(judul);

        TextView sub = new TextView(this);
        sub.setText("Sistem Maintenance & Monitoring");
        sub.setTextSize(15);
        sub.setGravity(Gravity.CENTER);
        layout.addView(sub);

        Button admin = new Button(this);
        admin.setText("ADMIN");
        layout.addView(admin);

        Button teknisi = new Button(this);
        teknisi.setText("TEKNISI");
        layout.addView(teknisi);

        // ADMIN dibuka melalui browser eksternal
        admin.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(ADMIN_URL)
                );
                startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // TEKNISI tetap menggunakan WebView
        teknisi.setOnClickListener(v -> bukaWeb(TEKNISI_URL));

        setContentView(layout);
    }

    private void bukaWeb(String alamat) {

        webView = new WebView(this);

        WebSettings setting = webView.getSettings();
        setting.setJavaScriptEnabled(true);
        setting.setDomStorageEnabled(true);
        setting.setDatabaseEnabled(true);
        setting.setUseWideViewPort(true);
        setting.setLoadWithOverviewMode(true);

        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        webView.loadUrl(alamat);

        setContentView(webView);
    }

    @Override
    public void onBackPressed() {

        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            webView = null;
            tampilMenu();
        }
    }
}
