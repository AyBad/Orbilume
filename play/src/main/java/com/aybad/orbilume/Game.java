package com.aybad.orbilume;
import com.android.billingclient.api.*;
import com.google.android.gms.ads.*;
import com.google.android.gms.ads.interstitial.*;
import com.google.android.gms.ads.rewarded.*;
import java.util.Collections;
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
  web=w;w.addJavascriptInterface(this,"Store");
  w.loadUrl("file:///android_asset/index.html");
 }
 WebView web;
 BillingClient billing;
 boolean owned;
 InterstitialAd inter;
 RewardedAd reward;
 void js(String code){runOnUiThread(()->web.evaluateJavascript(code,null));}
 @JavascriptInterface public boolean premium(){return owned;}
 @JavascriptInterface public void ready(){runOnUiThread(()->{
  MobileAds.initialize(this,status->runOnUiThread(this::load));
  billing=BillingClient.newBuilder(this)
    .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
    .enableAutoServiceReconnection()
    .setListener((r,list)->{
      if(r.getResponseCode()==0 && list!=null)for(Purchase p:list)check(p);
    }).build();
  billing.startConnection(new BillingClientStateListener(){
   public void onBillingServiceDisconnected(){}
   public void onBillingSetupFinished(BillingResult r){restore();}
  });
 });}
 void restore(){
  if(billing!=null&&billing.isReady())
   billing.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("inapp").build(),(r,list)->{
    if(r.getResponseCode()==0){owned=false;for(Purchase p:list)check(p);}
   });
 }
 protected void onResume(){super.onResume();restore();}
 protected void onDestroy(){if(billing!=null)billing.endConnection();super.onDestroy();}
 void check(Purchase p){
  if(p.getPurchaseState()!=Purchase.PurchaseState.PURCHASED||!p.getProducts().contains("no_ads"))return;
  owned=true;
  if(!p.isAcknowledged())billing.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(p.getPurchaseToken()).build(),r->{});
  js("if(!document.getElementById('veil').hidden && document.querySelector('h2').textContent==='Boutique')shop()");
 }
 @JavascriptInterface public void buy(){runOnUiThread(()->{
  if(billing==null||!billing.isReady()){unavailable();return;}
  QueryProductDetailsParams.Product product=QueryProductDetailsParams.Product.newBuilder().setProductId("no_ads").setProductType("inapp").build();
  billing.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(Collections.singletonList(product)).build(),(r,data)->runOnUiThread(()->{
   if(data.getProductDetailsList().isEmpty()){unavailable();return;}
   BillingFlowParams.ProductDetailsParams item=BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(data.getProductDetailsList().get(0)).build();
   if(billing.launchBillingFlow(this,BillingFlowParams.newBuilder().setProductDetailsParamsList(Collections.singletonList(item)).build()).getResponseCode()!=0)unavailable();
  }));
 });}
 void unavailable(){js("modal('Google Play indisponible','Vérifie ta connexion et ton compte Google Play.',[['Retour',shop]])");}
 void load(){
  if(owned)return;
  if(inter==null)InterstitialAd.load(this,getString(R.string.interstitial),new AdRequest.Builder().build(),new InterstitialAdLoadCallback(){
   public void onAdLoaded(InterstitialAd a){inter=a;}
  });
  if(reward==null)RewardedAd.load(this,getString(R.string.rewarded),new AdRequest.Builder().build(),new RewardedAdLoadCallback(){
   public void onAdLoaded(RewardedAd a){reward=a;}
  });
 }
 @JavascriptInterface public void show(boolean bonus){runOnUiThread(()->{
  if(owned){js("finishAd(true)");return;}
  FullScreenContentCallback callback=new FullScreenContentCallback(){
   public void onAdDismissedFullScreenContent(){js("finishAd(false)");load();}
   public void onAdFailedToShowFullScreenContent(AdError e){onAdDismissedFullScreenContent();}
  };
  if(bonus&&reward!=null){
   RewardedAd a=reward;reward=null;a.setFullScreenContentCallback(callback);a.show(this,x->js("finishAd(true)"));
  }else if(!bonus&&inter!=null){
   InterstitialAd a=inter;inter=null;a.setFullScreenContentCallback(callback);a.show(this);
  }else callback.onAdDismissedFullScreenContent();
 });}
}
