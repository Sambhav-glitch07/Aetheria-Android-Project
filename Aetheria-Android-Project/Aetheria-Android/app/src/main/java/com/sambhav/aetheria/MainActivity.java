package com.sambhav.aetheria;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.view.Gravity;
import android.content.res.Configuration;

public class MainActivity extends Activity {
    private static final String GAME_URL = "https://sambhav-glitch07.github.io/AETHERIA/";
    private FrameLayout root;
    private WebView webView;
    private View splash;
    private TextView status;
    private ProgressBar progress;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        applyImmersive();

        root = new FrameLayout(this);
        setContentView(root);
        buildSplash();
        buildWebView();
        webView.loadUrl(GAME_URL);
    }

    private void applyImmersive() {
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN
            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
    }

    private void buildSplash() {
        FrameLayout splashFrame = new FrameLayout(this);
        ImageView art = new ImageView(this);
        art.setImageResource(getResources().getIdentifier(
            "aetheria_loading", "drawable", getPackageName()));
        art.setScaleType(ImageView.ScaleType.CENTER_CROP);
        splashFrame.addView(art, new FrameLayout.LayoutParams(-1, -1));

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setGravity(Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        content.setPadding(48, 20, 48, 54);

        TextView title = new TextView(this);
        title.setText("AETHERIA");
        title.setTextColor(Color.WHITE);
        title.setTextSize(42);
        title.setLetterSpacing(0.22f);
        title.setTypeface(Typeface.create("serif", Typeface.BOLD));
        title.setGravity(Gravity.CENTER);
        content.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("THE LOST REALMS");
        subtitle.setTextColor(Color.rgb(205, 218, 235));
        subtitle.setTextSize(12);
        subtitle.setLetterSpacing(0.34f);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = 5;
        content.addView(subtitle, sp);

        status = new TextView(this);
        status.setText("ENTERING THE REALMS");
        status.setTextColor(Color.WHITE);
        status.setTextSize(10);
        status.setLetterSpacing(0.18f);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams st = new LinearLayout.LayoutParams(-1, -2);
        st.topMargin = 26;
        content.addView(status, st);

        progress = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        progress.setIndeterminate(true);
        progress.setProgressTintList(android.content.res.ColorStateList.valueOf(Color.rgb(67, 211, 240)));
        progress.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(0x667A8799));
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(420, 3);
        pp.topMargin = 12;
        content.addView(progress, pp);

        splashFrame.addView(content, new FrameLayout.LayoutParams(-1, -1));
        splash = splashFrame;
        root.addView(splash, new FrameLayout.LayoutParams(-1, -1));
    }

    private void buildWebView() {
        webView = new WebView(this);
        webView.setBackgroundColor(Color.BLACK);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setAllowFileAccess(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        webView.setLayerType(View.LAYER_TYPE_HARDWARE, null);
        webView.setWebChromeClient(new WebChromeClient() {
            @Override public void onProgressChanged(WebView view, int newProgress) {
                if (status != null && splash != null) {
                    status.setText(newProgress < 100 ? "LOADING THE LOST REALMS  ·  " + newProgress + "%" : "PREPARING WORLD");
                }
            }
        });
        webView.setWebViewClient(new WebViewClient() {
            @Override public void onPageFinished(WebView view, String url) {
                if (splash != null) {
                    root.removeView(splash);
                    splash = null;
                }
                applyImmersive();
            }
        });
        root.addView(webView, new FrameLayout.LayoutParams(-1, -1));
        webView.setVisibility(View.INVISIBLE);
        webView.setWebViewClient(new WebViewClient() {
            @Override public void onPageFinished(WebView view, String url) {
                view.setVisibility(View.VISIBLE);
                if (splash != null) {
                    root.removeView(splash);
                    splash = null;
                }
                applyImmersive();
            }
            @Override public void onReceivedError(WebView view, android.webkit.WebResourceRequest request,
                                                   android.webkit.WebResourceError error) {
                if (request.isForMainFrame() && status != null) {
                    status.setText("CONNECTION INTERRUPTED  ·  RETRYING");
                }
            }
        });
    }

    @Override public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) applyImmersive();
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (webView != null) { webView.stopLoading(); webView.destroy(); }
        super.onDestroy();
    }
}
