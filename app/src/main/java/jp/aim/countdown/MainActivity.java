package jp.aim.countdown;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.content.Intent;
public class MainActivity extends Activity {
 private WebView view;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  view = new WebView(this); setContentView(view);
  view.getSettings().setJavaScriptEnabled(true);
  view.setWebViewClient(new WebViewClient(){
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){
    String scheme=r.getUrl().getScheme();
    if("https".equals(scheme)){try{startActivity(new Intent(Intent.ACTION_VIEW,r.getUrl()));}catch(Exception ignored){} return true;}
    return !"file".equals(scheme);
   }
  });
  view.loadUrl("file:///android_asset/index.html");
 }
}
