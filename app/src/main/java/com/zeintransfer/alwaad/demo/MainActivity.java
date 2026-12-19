package com.zeintransfer.alwaad.demo;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.view.View;
import android.widget.TextView;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  WebView web = new WebView(this);
  web.setFitsSystemWindows(true);
  web.getSettings().setJavaScriptEnabled(true);
  web.getSettings().setAllowFileAccess(false);
  web.getSettings().setAllowContentAccess(false);
  web.getSettings().setBlockNetworkLoads(true);
  web.getSettings().setDomStorageEnabled(false);
  web.setWebViewClient(new WebViewClient() {
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) { return true; }
   @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) { return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0])); }
  });
  setContentView(web);
  try (InputStream in = getAssets().open("index.html"); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
   byte[] buffer = new byte[4096]; int n; while ((n = in.read(buffer)) != -1) out.write(buffer,0,n);
   web.loadDataWithBaseURL(null, out.toString(StandardCharsets.UTF_8.name()), "text/html", "UTF-8", null);
  } catch (Exception e) { TextView msg = new TextView(this); msg.setText("Demo could not be loaded."); setContentView(msg); }
 }
}
