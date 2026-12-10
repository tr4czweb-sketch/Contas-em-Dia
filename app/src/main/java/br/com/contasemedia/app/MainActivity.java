package br.com.contasemedia.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.view.Window;
import android.graphics.Color;
import android.util.Base64;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;

public class MainActivity extends Activity {
    private static final int CREATE_BACKUP = 4101;
    private ValueCallback<Uri[]> fileCallback;
    private String pendingBackup;
    private String pendingName;
    private WebView webView;
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window w = getWindow(); w.setStatusBarColor(Color.rgb(0,0,0)); w.setNavigationBarColor(Color.rgb(0,0,0));
        webView = new WebView(this); webView.setBackgroundColor(Color.rgb(0,0,0));
        WebSettings settings = webView.getSettings(); settings.setJavaScriptEnabled(true); settings.setDomStorageEnabled(true); settings.setDatabaseEnabled(true); settings.setAllowFileAccess(true); settings.setAllowContentAccess(true);
        webView.addJavascriptInterface(new AndroidBridge(), "AndroidBridge");
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback, FileChooserParams params) {
                if (fileCallback != null) fileCallback.onReceiveValue(null); fileCallback = callback;
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT); intent.addCategory(Intent.CATEGORY_OPENABLE); intent.setType("*/*"); intent.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"application/json", "application/octet-stream", "text/plain"});
                try { startActivityForResult(intent, 4102); } catch (Exception e) { fileCallback = null; return false; } return true;
            }
        });
        setContentView(webView);
        if (savedInstanceState == null) webView.loadUrl("file:///android_asset/index.html"); else webView.restoreState(savedInstanceState);
    }
    public class AndroidBridge {
        @JavascriptInterface public void saveBackup(String base64, String filename) {
            pendingBackup = base64; pendingName = filename;
            runOnUiThread(() -> { Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT); intent.addCategory(Intent.CATEGORY_OPENABLE); intent.setType("application/json"); intent.putExtra(Intent.EXTRA_TITLE, pendingName); startActivityForResult(intent, CREATE_BACKUP); });
        }
    }
    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CREATE_BACKUP && resultCode == RESULT_OK && data != null && pendingBackup != null) {
            try { OutputStream out = getContentResolver().openOutputStream(data.getData()); out.write(Base64.decode(pendingBackup, Base64.DEFAULT)); out.close(); webView.evaluateJavascript("document.getElementById('toast').textContent='Backup salvo no local escolhido.';document.getElementById('toast').classList.add('show');", null); }
            catch (Exception e) { webView.evaluateJavascript("alert('Não foi possível salvar o backup.');", null); }
            pendingBackup = null;
        } else if (requestCode == 4102 && fileCallback != null) {
            Uri[] results = resultCode == RESULT_OK && data != null ? new Uri[]{data.getData()} : null; fileCallback.onReceiveValue(results); fileCallback = null;
        }
    }
    @Override protected void onSaveInstanceState(Bundle outState) { super.onSaveInstanceState(outState); if (webView != null) webView.saveState(outState); }
    @Override public void onBackPressed() { if (webView != null && webView.canGoBack()) webView.goBack(); else super.onBackPressed(); }
}
