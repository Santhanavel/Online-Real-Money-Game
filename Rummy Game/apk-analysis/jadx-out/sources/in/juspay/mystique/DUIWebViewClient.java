package in.juspay.mystique;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes3.dex */
public class DUIWebViewClient extends WebViewClient {
    private String[] a;

    public DUIWebViewClient(String[] strArr) {
        this.a = strArr;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        boolean z = false;
        for (String str2 : this.a) {
            if (str.equals(str2)) {
                z = true;
                break;
            }
        }
        if (!z) {
            webView.loadDataWithBaseURL("http://juspay.in", "<html></html>", "text/html", "utf-8", null);
            webView.stopLoading();
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        boolean z = false;
        for (String str2 : this.a) {
            if (str.equals(str2)) {
                z = true;
                break;
            }
        }
        if (!z) {
            webView.loadDataWithBaseURL("http://juspay.in", "<html></html>", "text/html", "utf-8", null);
            webView.stopLoading();
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        webView.loadUrl(str);
        return true;
    }
}
