package in.juspay.mystique;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class DynamicUI {
    private WebView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DuiLogger f5676b;
    private Activity c;
    private Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ErrorCallback f5677e;
    private JsInterface f;
    private FrameLayout g;
    private HashMap<String, ViewGroup> h;
    private Renderer i;
    private InflateView j;
    private e k;
    private Map<String, Object> l;

    class a implements DuiLogger {
        a(DynamicUI dynamicUI) {
        }

        @Override // in.juspay.mystique.DuiLogger
        public void d(String str, String str2) {
        }

        @Override // in.juspay.mystique.DuiLogger
        public void e(String str, String str2) {
        }

        @Override // in.juspay.mystique.DuiLogger
        public void i(String str, String str2) {
        }
    }

    class b extends WebChromeClient {
        b(DynamicUI dynamicUI) {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (DynamicUI.this.a == null) {
                    DynamicUI.this.b("browser null, call start first");
                } else if (Build.VERSION.SDK_INT >= 19) {
                    DynamicUI.this.a.evaluateJavascript(this.a, null);
                } else {
                    DynamicUI.this.a.loadUrl("javascript:" + this.a);
                }
            } catch (Exception e2) {
                DynamicUI.this.b("Exception :" + DynamicUI.this.a(e2));
                DynamicUI.this.f5677e.onError("addJsToWebView", "" + DynamicUI.this.a(e2));
            } catch (OutOfMemoryError e3) {
                DynamicUI.this.b("OutOfMemoryError :" + DynamicUI.this.a(e3));
                DynamicUI.this.f5677e.onError("addJsToWebView", "" + DynamicUI.this.a(e3));
            }
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            DynamicUI.this.a.loadUrl(this.a);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    public DynamicUI(Context context, FrameLayout frameLayout, String[] strArr, Bundle bundle, ErrorCallback errorCallback) {
        this(context, frameLayout, strArr, errorCallback);
    }

    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    public void addJavascriptInterface(Object obj, String str) {
        this.a.addJavascriptInterface(obj, str);
    }

    public void addJsToWebView(String str) {
        boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
        c cVar = new c(str);
        if (z) {
            cVar.run();
        } else {
            new Handler(Looper.getMainLooper()).post(cVar);
        }
    }

    public String addToContainerList(ViewGroup viewGroup) {
        String string = UUID.randomUUID().toString();
        this.h.put(string, viewGroup);
        return string;
    }

    public void addToScreenMap(String str, Object obj) {
        this.l.put(str, obj);
    }

    InflateView c() {
        return this.j;
    }

    Renderer d() {
        return this.i;
    }

    public void destroy() {
        WebView webView = this.a;
        if (webView == null) {
            b("Browser is not present");
            return;
        }
        webView.loadDataWithBaseURL("http://juspay.in", "<html></html>", "text/html", "utf-8", null);
        this.a.stopLoading();
        this.a.destroy();
    }

    public void forceSaveState() {
        addJsToWebView("window.callUICallback(forceSaveState,'failure');");
    }

    public ErrorCallback getErrorCallback() {
        return this.f5677e;
    }

    public e getHandler() {
        return this.k;
    }

    public JsInterface getJsInterface() {
        return this.f;
    }

    public DuiLogger getLogger() {
        return this.f5676b;
    }

    public String getState() throws Exception {
        return this.f.getState();
    }

    public Object getViewFromScreenName(String str) {
        if (this.l.containsKey(str)) {
            return this.l.get(str);
        }
        return null;
    }

    public void loadURL(String str) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            this.a.loadUrl(str);
        } else {
            new Handler(Looper.getMainLooper()).post(new d(str));
        }
    }

    public void onActivityLifeCycleEvent(String str) {
        addJsToWebView("window.onActivityLifeCycleEvent('" + str + "')");
    }

    public void onBackPressed() {
        addJsToWebView("window.onBackpressed()");
    }

    public void removeFromContainerList(String str) {
        this.h.remove(str);
    }

    public void resetActivity() {
        this.c = null;
        if (c() != null) {
            c().d();
        }
    }

    public void setActivity(Activity activity) {
        if (this.c != activity) {
            this.h = new HashMap<>();
            if (c() != null) {
                c().d();
            }
        }
        this.c = activity;
        this.d = activity.getApplicationContext();
    }

    public void setContainer(FrameLayout frameLayout) {
        this.g = frameLayout;
    }

    public void setErrorCallback(ErrorCallback errorCallback) {
        this.f5677e = errorCallback;
    }

    public void setHandler(e eVar) {
        this.k = eVar;
    }

    public void setInitialVariables() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.PHONE_BRAND, String.valueOf(Build.BRAND));
            jSONObject.put("model", String.valueOf(Build.MODEL));
            jSONObject.put("os_version", String.valueOf(Build.VERSION.RELEASE));
            jSONObject.put("locale", Locale.getDefault().getDisplayLanguage());
            jSONObject.put("app_name", String.valueOf(this.d.getApplicationInfo().loadLabel(this.d.getPackageManager())));
            jSONObject.put("apiLevel", Build.VERSION.SDK_INT);
            DisplayMetrics displayMetrics = this.d.getResources().getDisplayMetrics();
            jSONObject.put("screen_height", String.valueOf(displayMetrics.heightPixels));
            jSONObject.put("screen_width", String.valueOf(displayMetrics.widthPixels));
            jSONObject.put("screen_ppi", String.valueOf(displayMetrics.xdpi));
            addJsToWebView("window.__DEVICE_DETAILS=" + jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    public void setLogger(DuiLogger duiLogger) {
        this.f5676b = duiLogger;
    }

    public void setState(String str) throws Exception {
        this.f.setState(str);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.a.setWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        this.a.setWebViewClient(webViewClient);
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    public DynamicUI(Context context, FrameLayout frameLayout, String[] strArr, ErrorCallback errorCallback) {
        this.f5676b = new a(this);
        this.f5677e = errorCallback;
        if (context instanceof Activity) {
            this.c = (Activity) context;
        }
        this.d = context.getApplicationContext();
        this.g = frameLayout;
        this.l = new HashMap();
        this.h = new HashMap<>();
        this.a = new WebView(this.d);
        a(strArr);
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null && frameLayout2.isHardwareAccelerated()) {
            this.g.setLayerType(2, null);
        }
        this.a.getSettings().setJavaScriptEnabled(true);
        this.f = new JsInterface(this);
        this.i = new Renderer(this);
        this.j = new InflateView(this);
        this.a.addJavascriptInterface(this.f, "Android");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        this.f5676b.e("DynamicUI", str);
    }

    Context b() {
        return this.d;
    }

    Activity a() {
        return this.c;
    }

    ViewGroup a(String str) {
        if (str == null) {
            return this.g;
        }
        return this.h.get(str);
    }

    private void a(String[] strArr) {
        int identifier = this.d.getResources().getIdentifier("is_dui_debuggable", "string", this.d.getPackageName());
        if (identifier != 0) {
            if (this.d.getString(identifier).equalsIgnoreCase("true")) {
                this.a.setWebChromeClient(new WebChromeClient());
            } else {
                this.a.setWebChromeClient(new b(this));
            }
            this.a.setWebViewClient(new DUIWebViewClient(strArr));
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.a.getSettings().setAllowFileAccessFromFileURLs(true);
            this.a.getSettings().setAllowUniversalAccessFromFileURLs(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Object obj) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : ((Exception) obj).getStackTrace()) {
            sb.append(stackTraceElement.toString());
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        return sb.toString();
    }
}
