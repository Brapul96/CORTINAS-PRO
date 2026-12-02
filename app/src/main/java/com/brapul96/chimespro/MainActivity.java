package com.brapul96.chimespro;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.view.View;
import android.view.WindowManager;
import androidx.webkit.WebViewAssetLoader;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle b) {
 super.onCreate(b);
 getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
 setVolumeControlStream(android.media.AudioManager.STREAM_MUSIC);
 web=new WebView(this); setContentView(web);
 web.setBackgroundColor(0xff101114);
 WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setMediaPlaybackRequiresUserGesture(false); s.setAllowFileAccess(false); s.setAllowContentAccess(false);
 WebViewAssetLoader loader=new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
 web.setWebViewClient(new WebViewClient(){@Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){return loader.shouldInterceptRequest(r.getUrl());} @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return !("appassets.androidplatform.net".equals(r.getUrl().getHost()));}});
 web.loadUrl("https://appassets.androidplatform.net/assets/index.html");
 immersive();
 }
 private void immersive(){getWindow().getDecorView().setSystemUiVisibility(5894);}
 @Override public void onWindowFocusChanged(boolean f){super.onWindowFocusChanged(f);if(f)immersive();}
 @Override protected void onPause(){if(web!=null)web.evaluateJavascript("if(typeof stopAll==='function')stopAll(.25)",null);super.onPause();}
}
