package com.example.gravityfruit;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Create Full Screen WebView
        WebView gameView = new WebView(this);

        // Configure for Gaming
        WebSettings settings = gameView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);

        // Remove scrollbars (Immersive)
        gameView.setVerticalScrollBarEnabled(false);
        gameView.setHorizontalScrollBarEnabled(false);

        gameView.setWebViewClient(new WebViewClient());

        // LOAD THE GAME
        gameView.loadUrl("file:///android_asset/game.html");

        setContentView(gameView);
    }
}