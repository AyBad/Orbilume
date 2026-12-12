package com.aybad.orbilume;
import android.webkit.*;
import android.view.*;
public class Game extends android.app.Activity {
 protected void onCreate(android.os.Bundle b){
  super.onCreate(b);
  WebView w=new WebView(this);
  w.setBackgroundColor(0xff100c27);
  w.getSettings().setJavaScriptEnabled(true);
  w.getSettings().setDomStorageEnabled(true);
  w.getSettings().setAllowFileAccess(false);
  w.setWebViewClient(new WebViewClient(){
   public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}
  });
  w.setOnApplyWindowInsetsListener((v,i)->{
   v.setPadding(i.getSystemWindowInsetLeft(),i.getSystemWindowInsetTop(),i.getSystemWindowInsetRight(),i.getSystemWindowInsetBottom());return i;
  });
  setContentView(w);
  w.loadUrl("file:///android_asset/index.html");
 }
}
