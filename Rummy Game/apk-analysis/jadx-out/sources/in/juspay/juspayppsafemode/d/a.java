package in.juspay.juspayppsafemode.d;

import android.app.Activity;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.juspayppsafemode.GlobalConstants;
import in.juspay.juspayppsafemode.JuspaySafeModeActivity;
import in.juspay.juspayppsafemode.R;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a extends WebViewClient {
    public static final String c = a.class.getSimpleName();
    public final Activity a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f5675b;

    public a(Activity activity, JSONObject jSONObject) {
        this.a = activity;
        this.f5675b = jSONObject;
    }

    public final void a() {
        View viewFindViewById = this.a.findViewById(R.id.loader_root);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public final void a(String str) {
        if (str == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = this.f5675b.optJSONArray("regexes");
            String strOptString = this.f5675b.optString(PaymentConstants.URL, null);
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString2 = jSONArrayOptJSONArray.optString(i, null);
                    if (strOptString2 != null && Pattern.compile(strOptString2).matcher(str).matches()) {
                        Log.d(c, "REGEX:: " + strOptString2 + " was matched with current URL:: " + str);
                        if (this.a instanceof JuspaySafeModeActivity) {
                            ((JuspaySafeModeActivity) this.a).b(GlobalConstants.ErrorCode.PENDING_ORDER_STATUS);
                        }
                    }
                }
            }
            if (strOptString == null || !str.startsWith(strOptString)) {
                return;
            }
            Log.d(c, "RETURN URL:: " + strOptString + " was matched with current URL:: " + str);
            if (this.a instanceof JuspaySafeModeActivity) {
                ((JuspaySafeModeActivity) this.a).b(GlobalConstants.ErrorCode.PENDING_ORDER_STATUS);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Log.d(c, "onPageFinished:: " + str);
        a();
        a(str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Log.d(c, "onPageStarted:: " + str);
        View viewFindViewById = this.a.findViewById(R.id.loader_root);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        Log.d(c, "onReceivedError:: " + str2);
        a();
        a(str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        Log.d(c, "onReceivedError:: " + webResourceRequest.getUrl());
        a();
        a(webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return false;
    }
}
