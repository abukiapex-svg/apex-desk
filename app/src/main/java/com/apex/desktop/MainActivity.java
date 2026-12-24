
package com.apex.desktop;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    private WebView desktop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN
            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );

        desktop = new WebView(this);
        desktop.setWebViewClient(new WebViewClient());

        WebSettings settings = desktop.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);

        setContentView(desktop);
        desktop.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        if (desktop.canGoBack()) {
            desktop.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
