package ao.factcash;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.print.PrintManager;
import android.content.Context;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state) { super.onCreate(state); web=new WebView(this); setContentView(web); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setAllowFileAccess(true); web.getSettings().setAllowContentAccess(false); web.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, String url){return true;} }); web.addJavascriptInterface(new Object(){ @android.webkit.JavascriptInterface public void printReceipt(){runOnUiThread(()->{PrintManager pm=(PrintManager)getSystemService(Context.PRINT_SERVICE); pm.print("FactCash",web.createPrintDocumentAdapter("FactCash"),null);});} },"FactCashNative"); web.loadUrl("file:///android_asset/index.html"); }
 @Override public void onBackPressed(){super.onBackPressed();}
}
