package com.reactnativecommunity.webview;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Environment;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.g0;
import com.facebook.react.views.scroll.OnScrollDispatchHelper;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.facebook.react.views.scroll.ScrollEvent;
import com.facebook.react.views.scroll.ScrollEventType;
import com.reactnativecommunity.webview.e.h;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = "RNCWebView")
public class RNCWebViewManager extends SimpleViewManager<WebView> {
    protected static final String BLANK_URL = "about:blank";
    public static final int COMMAND_CLEAR_CACHE = 1001;
    public static final int COMMAND_CLEAR_FORM_DATA = 1000;
    public static final int COMMAND_CLEAR_HISTORY = 1002;
    public static final int COMMAND_FOCUS = 8;
    public static final int COMMAND_GO_BACK = 1;
    public static final int COMMAND_GO_FORWARD = 2;
    public static final int COMMAND_INJECT_JAVASCRIPT = 6;
    public static final int COMMAND_LOAD_URL = 7;
    public static final int COMMAND_POST_MESSAGE = 5;
    public static final int COMMAND_RELOAD = 3;
    public static final int COMMAND_STOP_LOADING = 4;
    protected static final String HTML_ENCODING = "UTF-8";
    protected static final String HTML_MIME_TYPE = "text/html";
    protected static final String HTTP_METHOD_POST = "POST";
    protected static final String JAVASCRIPT_INTERFACE = "ReactNativeWebView";
    protected static final String REACT_CLASS = "RNCWebView";
    protected static final int SHOULD_OVERRIDE_URL_LOADING_TIMEOUT = 250;
    private static final String TAG = "RNCWebViewManager";
    protected boolean mAllowsFullscreenVideo;
    protected String mUserAgent;
    protected String mUserAgentWithApplicationName;
    protected e mWebChromeClient;
    protected com.reactnativecommunity.webview.d mWebViewConfig;

    class a implements com.reactnativecommunity.webview.d {
        a(RNCWebViewManager rNCWebViewManager) {
        }

        @Override // com.reactnativecommunity.webview.d
        public void a(WebView webView) {
        }
    }

    class b implements DownloadListener {
        final /* synthetic */ f a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g0 f5119b;

        b(RNCWebViewManager rNCWebViewManager, f fVar, g0 g0Var) {
            this.a = fVar;
            this.f5119b = g0Var;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            this.a.setIgnoreErrFailedForThisURL(str);
            RNCWebViewModule module = RNCWebViewManager.getModule(this.f5119b);
            try {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                String strGuessFileName = URLUtil.guessFileName(str, str3, str4);
                String str5 = "Downloading " + strGuessFileName;
                try {
                    URL url = new URL(str);
                    request.addRequestHeader("Cookie", CookieManager.getInstance().getCookie(url.getProtocol() + "://" + url.getHost()));
                } catch (MalformedURLException e2) {
                    Log.w(RNCWebViewManager.TAG, "Error getting cookie for DownloadManager", e2);
                }
                request.addRequestHeader("User-Agent", str2);
                request.setTitle(strGuessFileName);
                request.setDescription(str5);
                request.allowScanningByMediaScanner();
                request.setNotificationVisibility(1);
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strGuessFileName);
                module.setDownloadRequest(request);
                if (module.grantFileDownloaderPermissions()) {
                    module.downloadFile();
                }
            } catch (IllegalArgumentException e3) {
                Log.w(RNCWebViewManager.TAG, "Unsupported URI, aborting download", e3);
            }
        }
    }

    class c extends e {
        final /* synthetic */ Activity n;
        final /* synthetic */ int o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RNCWebViewManager rNCWebViewManager, ReactContext reactContext, WebView webView, Activity activity, int i) {
            super(reactContext, webView);
            this.n = activity;
            this.o = i;
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (this.c == null) {
                return;
            }
            ViewGroup viewGroupB = b();
            if (viewGroupB.getRootView() != this.f5120b.getRootView()) {
                this.f5120b.getRootView().setVisibility(0);
            } else {
                this.f5120b.setVisibility(0);
            }
            if (Build.VERSION.SDK_INT >= 19) {
                this.n.getWindow().clearFlags(512);
            }
            viewGroupB.removeView(this.c);
            this.d.onCustomViewHidden();
            this.c = null;
            this.d = null;
            this.n.setRequestedOrientation(this.o);
            this.a.removeLifecycleEventListener(this);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            if (this.c != null) {
                customViewCallback.onCustomViewHidden();
                return;
            }
            this.c = view;
            this.d = customViewCallback;
            this.n.setRequestedOrientation(-1);
            if (Build.VERSION.SDK_INT >= 19) {
                this.c.setSystemUiVisibility(7942);
                this.n.getWindow().setFlags(512, 512);
            }
            this.c.setBackgroundColor(-16777216);
            ViewGroup viewGroupB = b();
            viewGroupB.addView(this.c, e.m);
            if (viewGroupB.getRootView() != this.f5120b.getRootView()) {
                this.f5120b.getRootView().setVisibility(8);
            } else {
                this.f5120b.setVisibility(8);
            }
            this.a.addLifecycleEventListener(this);
        }
    }

    class d extends e {
        d(RNCWebViewManager rNCWebViewManager, ReactContext reactContext, WebView webView) {
            super(reactContext, webView);
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }
    }

    protected static class e extends WebChromeClient implements LifecycleEventListener {
        protected static final FrameLayout.LayoutParams m = new FrameLayout.LayoutParams(-1, -1, 17);
        protected ReactContext a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected View f5120b;
        protected View c;
        protected WebChromeClient.CustomViewCallback d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected PermissionRequest f5121e;
        protected List<String> f;
        protected GeolocationPermissions.Callback g;
        protected String h;
        protected boolean i = false;
        protected List<String> j = new ArrayList();
        protected f.b k = null;

        @TargetApi(21)
        private com.facebook.react.modules.core.f l = new com.facebook.react.modules.core.f() { // from class: com.reactnativecommunity.webview.a
            @Override // com.facebook.react.modules.core.f
            public final boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
                return this.a.c(i, strArr, iArr);
            }
        };

        public e(ReactContext reactContext, WebView webView) {
            this.a = reactContext;
            this.f5120b = webView;
        }

        private com.facebook.react.modules.core.e a() {
            ComponentCallbacks2 currentActivity = this.a.getCurrentActivity();
            if (currentActivity == null) {
                throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
            }
            if (currentActivity instanceof com.facebook.react.modules.core.e) {
                return (com.facebook.react.modules.core.e) currentActivity;
            }
            throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
        }

        private synchronized void d(List<String> list) {
            if (this.i) {
                this.j.addAll(list);
                return;
            }
            com.facebook.react.modules.core.e eVarA = a();
            this.i = true;
            eVarA.requestPermissions((String[]) list.toArray(new String[0]), 3, this.l);
            this.j.clear();
        }

        protected ViewGroup b() {
            return (ViewGroup) this.a.getCurrentActivity().findViewById(R.id.content);
        }

        public /* synthetic */ boolean c(int i, String[] strArr, int[] iArr) {
            PermissionRequest permissionRequest;
            List<String> list;
            List<String> list2;
            List<String> list3;
            List<String> list4;
            GeolocationPermissions.Callback callback;
            String str;
            this.i = false;
            boolean z = false;
            for (int i2 = 0; i2 < strArr.length; i2++) {
                String str2 = strArr[i2];
                boolean z2 = iArr[i2] == 0;
                if (str2.equals("android.permission.ACCESS_FINE_LOCATION") && (callback = this.g) != null && (str = this.h) != null) {
                    if (z2) {
                        callback.invoke(str, true, false);
                    } else {
                        callback.invoke(str, false, false);
                    }
                    this.g = null;
                    this.h = null;
                }
                if (str2.equals("android.permission.RECORD_AUDIO")) {
                    if (z2 && (list4 = this.f) != null) {
                        list4.add("android.webkit.resource.AUDIO_CAPTURE");
                    }
                    z = true;
                }
                if (str2.equals("android.permission.CAMERA")) {
                    if (z2 && (list3 = this.f) != null) {
                        list3.add("android.webkit.resource.VIDEO_CAPTURE");
                    }
                    z = true;
                }
                if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                    if (z2 && (list2 = this.f) != null) {
                        list2.add("android.webkit.resource.PROTECTED_MEDIA_ID");
                    }
                    z = true;
                }
            }
            if (z && (permissionRequest = this.f5121e) != null && (list = this.f) != null) {
                permissionRequest.grant((String[]) list.toArray(new String[0]));
                this.f5121e = null;
                this.f = null;
            }
            if (this.j.isEmpty()) {
                return true;
            }
            d(this.j);
            return false;
        }

        public void e(f.b bVar) {
            this.k = bVar;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            ((WebView.WebViewTransport) message.obj).setWebView(new WebView(webView.getContext()));
            message.sendToTarget();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            if (androidx.core.content.b.a(this.a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                callback.invoke(str, true, false);
                return;
            }
            this.g = callback;
            this.h = str;
            d(Collections.singletonList("android.permission.ACCESS_FINE_LOCATION"));
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostDestroy() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostPause() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostResume() {
            View view;
            if (Build.VERSION.SDK_INT < 19 || (view = this.c) == null || view.getSystemUiVisibility() == 7942) {
                return;
            }
            this.c.setSystemUiVisibility(7942);
        }

        @Override // android.webkit.WebChromeClient
        @TargetApi(21)
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            this.f = new ArrayList();
            ArrayList arrayList = new ArrayList();
            String[] resources = permissionRequest.getResources();
            int length = resources.length;
            int i = 0;
            while (true) {
                String str = null;
                if (i >= length) {
                    break;
                }
                String str2 = resources[i];
                if (str2.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                    str = "android.permission.RECORD_AUDIO";
                } else if (str2.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    str = "android.permission.CAMERA";
                } else if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                    str = "android.webkit.resource.PROTECTED_MEDIA_ID";
                }
                if (str != null) {
                    if (androidx.core.content.b.a(this.a, str) == 0) {
                        this.f.add(str2);
                    } else {
                        arrayList.add(str);
                    }
                }
                i++;
            }
            if (arrayList.isEmpty()) {
                permissionRequest.grant((String[]) this.f.toArray(new String[0]));
                this.f = null;
            } else {
                this.f5121e = permissionRequest;
                d(arrayList);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            String url = webView.getUrl();
            if (this.k.a()) {
                return;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("target", webView.getId());
            writableMapCreateMap.putString("title", webView.getTitle());
            writableMapCreateMap.putString(PaymentConstants.URL, url);
            writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
            writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
            writableMapCreateMap.putDouble("progress", i / 100.0f);
            ((f) webView).f(webView, new com.reactnativecommunity.webview.e.d(webView.getId(), writableMapCreateMap));
        }

        @Override // android.webkit.WebChromeClient
        @TargetApi(21)
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            return RNCWebViewManager.getModule(this.a).startPhotoPickerIntent(valueCallback, fileChooserParams.getAcceptTypes(), fileChooserParams.getMode() == 1);
        }
    }

    protected static class f extends WebView implements LifecycleEventListener {
        protected String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected String f5122b;
        protected boolean c;
        protected String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected g f5123e;
        protected CatalystInstance f;
        protected boolean g;
        private OnScrollDispatchHelper h;
        protected boolean i;
        protected boolean j;
        protected b k;
        WebChromeClient l;

        class a implements Runnable {
            final /* synthetic */ WebView a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f5124b;
            final /* synthetic */ f c;

            a(WebView webView, String str, f fVar) {
                this.a = webView;
                this.f5124b = str;
                this.c = fVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                g gVar = f.this.f5123e;
                if (gVar == null) {
                    return;
                }
                WebView webView = this.a;
                WritableMap writableMapA = gVar.a(webView, webView.getUrl());
                writableMapA.putString(Labels.Device.DATA, this.f5124b);
                f fVar = f.this;
                if (fVar.f != null) {
                    this.c.i("onMessage", writableMapA);
                } else {
                    fVar.f(this.a, new com.reactnativecommunity.webview.e.f(this.a.getId(), writableMapA));
                }
            }
        }

        protected static class b {
            private boolean a = false;

            protected b() {
            }

            public boolean a() {
                return this.a;
            }

            public void b(boolean z) {
                this.a = z;
            }
        }

        protected class c {
            f a;

            c(f fVar) {
                this.a = fVar;
            }

            @JavascriptInterface
            public void postMessage(String str) {
                this.a.h(str);
            }
        }

        public f(g0 g0Var) {
            super(g0Var);
            this.c = false;
            this.g = false;
            this.i = false;
            this.j = false;
            d();
            this.k = new b();
        }

        public void a() {
            String str;
            if (!getSettings().getJavaScriptEnabled() || (str = this.a) == null || TextUtils.isEmpty(str)) {
                return;
            }
            g("(function() {\n" + this.a + ";\n})();");
        }

        public void b() {
            String str;
            if (!getSettings().getJavaScriptEnabled() || (str = this.f5122b) == null || TextUtils.isEmpty(str)) {
                return;
            }
            g("(function() {\n" + this.f5122b + ";\n})();");
        }

        protected void c() {
            setWebViewClient(null);
            destroy();
        }

        protected void d() {
            ReactContext reactContext = (ReactContext) getContext();
            if (reactContext != null) {
                this.f = reactContext.getCatalystInstance();
            }
        }

        @Override // android.webkit.WebView
        public void destroy() {
            WebChromeClient webChromeClient = this.l;
            if (webChromeClient != null) {
                webChromeClient.onHideCustomView();
            }
            super.destroy();
        }

        protected c e(f fVar) {
            return new c(fVar);
        }

        protected void f(WebView webView, com.facebook.react.uimanager.events.c cVar) {
            ((UIManagerModule) ((ReactContext) webView.getContext()).getNativeModule(UIManagerModule.class)).getEventDispatcher().c(cVar);
        }

        protected void g(String str) {
            if (Build.VERSION.SDK_INT >= 19) {
                evaluateJavascript(str, null);
                return;
            }
            try {
                loadUrl("javascript:" + URLEncoder.encode(str, RNCWebViewManager.HTML_ENCODING));
            } catch (UnsupportedEncodingException e2) {
                throw new RuntimeException(e2);
            }
        }

        public g getRNCWebViewClient() {
            return this.f5123e;
        }

        public void h(String str) {
            if (this.f5123e != null) {
                post(new a(this, str, this));
                return;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString(Labels.Device.DATA, str);
            if (this.f != null) {
                i("onMessage", writableMapCreateMap);
            } else {
                f(this, new com.reactnativecommunity.webview.e.f(getId(), writableMapCreateMap));
            }
        }

        protected void i(String str, WritableMap writableMap) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putMap("nativeEvent", writableMap);
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            writableNativeArray.pushMap(writableNativeMap);
            this.f.callFunction(this.d, str, writableNativeArray);
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostDestroy() {
            c();
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostPause() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostResume() {
        }

        @Override // android.webkit.WebView, android.view.View
        protected void onScrollChanged(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
            if (this.i) {
                if (this.h == null) {
                    this.h = new OnScrollDispatchHelper();
                }
                if (this.h.onScrollChanged(i, i2)) {
                    f(this, ScrollEvent.obtain(getId(), ScrollEventType.SCROLL, i, i2, this.h.getXFlingVelocity(), this.h.getYFlingVelocity(), computeHorizontalScrollRange(), computeVerticalScrollRange(), getWidth(), getHeight()));
                }
            }
        }

        @Override // android.webkit.WebView, android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            if (this.g) {
                f(this, new com.facebook.react.uimanager.events.b(getId(), i, i2));
            }
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (this.j) {
                requestDisallowInterceptTouchEvent(true);
            }
            return super.onTouchEvent(motionEvent);
        }

        public void setBasicAuthCredential(com.reactnativecommunity.webview.b bVar) {
            this.f5123e.c(bVar);
        }

        public void setHasScrollEvent(boolean z) {
            this.i = z;
        }

        public void setIgnoreErrFailedForThisURL(String str) {
            this.f5123e.d(str);
        }

        public void setInjectedJavaScript(String str) {
            this.a = str;
        }

        public void setInjectedJavaScriptBeforeContentLoaded(String str) {
            this.f5122b = str;
        }

        public void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(boolean z) {
        }

        public void setInjectedJavaScriptForMainFrameOnly(boolean z) {
        }

        @SuppressLint({"AddJavascriptInterface"})
        public void setMessagingEnabled(boolean z) {
            if (this.c == z) {
                return;
            }
            this.c = z;
            if (z) {
                addJavascriptInterface(e(this), RNCWebViewManager.JAVASCRIPT_INTERFACE);
            } else {
                removeJavascriptInterface(RNCWebViewManager.JAVASCRIPT_INTERFACE);
            }
        }

        public void setMessagingModuleName(String str) {
            this.d = str;
        }

        public void setNestedScrollEnabled(boolean z) {
            this.j = z;
        }

        public void setSendContentSizeChangeEvents(boolean z) {
            this.g = z;
        }

        @Override // android.webkit.WebView
        public void setWebChromeClient(WebChromeClient webChromeClient) {
            this.l = webChromeClient;
            super.setWebChromeClient(webChromeClient);
            if (webChromeClient instanceof e) {
                ((e) webChromeClient).e(this.k);
            }
        }

        @Override // android.webkit.WebView
        public void setWebViewClient(WebViewClient webViewClient) {
            super.setWebViewClient(webViewClient);
            if (webViewClient instanceof g) {
                g gVar = (g) webViewClient;
                this.f5123e = gVar;
                gVar.e(this.k);
            }
        }
    }

    public RNCWebViewManager() {
        this.mWebChromeClient = null;
        this.mAllowsFullscreenVideo = false;
        this.mUserAgent = null;
        this.mUserAgentWithApplicationName = null;
        this.mWebViewConfig = new a(this);
    }

    public static RNCWebViewModule getModule(ReactContext reactContext) {
        return (RNCWebViewModule) reactContext.getNativeModule(RNCWebViewModule.class);
    }

    protected f createRNCWebViewInstance(g0 g0Var) {
        return new f(g0Var);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b("goBack", 1);
        bVarA.b("goForward", 2);
        bVarA.b("reload", 3);
        bVarA.b("stopLoading", 4);
        bVarA.b("postMessage", 5);
        bVarA.b("injectJavaScript", 6);
        bVarA.b("loadUrl", 7);
        bVarA.b("requestFocus", 8);
        bVarA.b("clearFormData", Integer.valueOf(COMMAND_CLEAR_FORM_DATA));
        bVarA.b("clearCache", Integer.valueOf(COMMAND_CLEAR_CACHE));
        bVarA.b("clearHistory", Integer.valueOf(COMMAND_CLEAR_HISTORY));
        return bVarA.a();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = com.facebook.react.common.c.b();
        }
        exportedCustomDirectEventTypeConstants.put("topLoadingProgress", com.facebook.react.common.c.d("registrationName", "onLoadingProgress"));
        exportedCustomDirectEventTypeConstants.put("topShouldStartLoadWithRequest", com.facebook.react.common.c.d("registrationName", "onShouldStartLoadWithRequest"));
        exportedCustomDirectEventTypeConstants.put(ScrollEventType.getJSEventName(ScrollEventType.SCROLL), com.facebook.react.common.c.d("registrationName", "onScroll"));
        exportedCustomDirectEventTypeConstants.put("topHttpError", com.facebook.react.common.c.d("registrationName", "onHttpError"));
        exportedCustomDirectEventTypeConstants.put("topRenderProcessGone", com.facebook.react.common.c.d("registrationName", "onRenderProcessGone"));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCWebView";
    }

    @com.facebook.react.uimanager.b1.a(name = "allowFileAccess")
    public void setAllowFileAccess(WebView webView, Boolean bool) {
        webView.getSettings().setAllowFileAccess(bool != null && bool.booleanValue());
    }

    @com.facebook.react.uimanager.b1.a(name = "allowFileAccessFromFileURLs")
    public void setAllowFileAccessFromFileURLs(WebView webView, boolean z) {
        webView.getSettings().setAllowFileAccessFromFileURLs(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "allowUniversalAccessFromFileURLs")
    public void setAllowUniversalAccessFromFileURLs(WebView webView, boolean z) {
        webView.getSettings().setAllowUniversalAccessFromFileURLs(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "allowsFullscreenVideo")
    public void setAllowsFullscreenVideo(WebView webView, Boolean bool) {
        this.mAllowsFullscreenVideo = bool != null && bool.booleanValue();
        setupWebChromeClient((ReactContext) webView.getContext(), webView);
    }

    @com.facebook.react.uimanager.b1.a(name = "applicationNameForUserAgent")
    public void setApplicationNameForUserAgent(WebView webView, String str) {
        if (str == null) {
            this.mUserAgentWithApplicationName = null;
        } else if (Build.VERSION.SDK_INT >= 17) {
            this.mUserAgentWithApplicationName = WebSettings.getDefaultUserAgent(webView.getContext()) + " " + str;
        }
        setUserAgentString(webView);
    }

    @com.facebook.react.uimanager.b1.a(name = "basicAuthCredential")
    public void setBasicAuthCredential(WebView webView, ReadableMap readableMap) {
        ((f) webView).setBasicAuthCredential((readableMap != null && readableMap.hasKey("username") && readableMap.hasKey("password")) ? new com.reactnativecommunity.webview.b(readableMap.getString("username"), readableMap.getString("password")) : null);
    }

    @com.facebook.react.uimanager.b1.a(name = "setBuiltInZoomControls")
    public void setBuiltInZoomControls(WebView webView, boolean z) {
        webView.getSettings().setBuiltInZoomControls(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "cacheEnabled")
    public void setCacheEnabled(WebView webView, boolean z) {
        if (!z) {
            webView.getSettings().setCacheMode(2);
            webView.getSettings().setAppCacheEnabled(false);
            return;
        }
        Context context = webView.getContext();
        if (context != null) {
            webView.getSettings().setAppCachePath(context.getCacheDir().getAbsolutePath());
            webView.getSettings().setCacheMode(-1);
            webView.getSettings().setAppCacheEnabled(true);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    @com.facebook.react.uimanager.b1.a(name = "cacheMode")
    public void setCacheMode(WebView webView, String str) {
        byte b2;
        Integer num;
        switch (str) {
            case "LOAD_NO_CACHE":
                b2 = 2;
                break;
            case "LOAD_DEFAULT":
                b2 = 3;
                break;
            case "LOAD_CACHE_ELSE_NETWORK":
                b2 = 1;
                break;
            case "LOAD_CACHE_ONLY":
                b2 = 0;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            num = 3;
        } else if (b2 != 1) {
            num = b2 != 2 ? -1 : 2;
        } else {
            num = 1;
        }
        webView.getSettings().setCacheMode(num.intValue());
    }

    @com.facebook.react.uimanager.b1.a(name = "setDisplayZoomControls")
    public void setDisplayZoomControls(WebView webView, boolean z) {
        webView.getSettings().setDisplayZoomControls(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "domStorageEnabled")
    public void setDomStorageEnabled(WebView webView, boolean z) {
        webView.getSettings().setDomStorageEnabled(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "forceDarkOn")
    public void setForceDarkOn(WebView webView, boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            if (androidx.webkit.b.a("FORCE_DARK")) {
                androidx.webkit.a.b(webView.getSettings(), z ? 2 : 0);
            }
            if (z && androidx.webkit.b.a("FORCE_DARK_STRATEGY")) {
                androidx.webkit.a.c(webView.getSettings(), 2);
            }
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "geolocationEnabled")
    public void setGeolocationEnabled(WebView webView, Boolean bool) {
        webView.getSettings().setGeolocationEnabled(bool != null && bool.booleanValue());
    }

    @com.facebook.react.uimanager.b1.a(name = "androidHardwareAccelerationDisabled")
    public void setHardwareAccelerationDisabled(WebView webView, boolean z) {
        if (z) {
            webView.setLayerType(1, null);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "incognito")
    public void setIncognito(WebView webView, boolean z) {
        if (z) {
            if (Build.VERSION.SDK_INT >= 21) {
                CookieManager.getInstance().removeAllCookies(null);
            } else {
                CookieManager.getInstance().removeAllCookie();
            }
            webView.getSettings().setCacheMode(2);
            webView.getSettings().setAppCacheEnabled(false);
            webView.clearHistory();
            webView.clearCache(true);
            webView.clearFormData();
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setSaveFormData(false);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "injectedJavaScript")
    public void setInjectedJavaScript(WebView webView, String str) {
        ((f) webView).setInjectedJavaScript(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "injectedJavaScriptBeforeContentLoaded")
    public void setInjectedJavaScriptBeforeContentLoaded(WebView webView, String str) {
        ((f) webView).setInjectedJavaScriptBeforeContentLoaded(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "injectedJavaScriptBeforeContentLoadedForMainFrameOnly")
    public void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(WebView webView, boolean z) {
        ((f) webView).setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "injectedJavaScriptForMainFrameOnly")
    public void setInjectedJavaScriptForMainFrameOnly(WebView webView, boolean z) {
        ((f) webView).setInjectedJavaScriptForMainFrameOnly(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "javaScriptCanOpenWindowsAutomatically")
    public void setJavaScriptCanOpenWindowsAutomatically(WebView webView, boolean z) {
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "javaScriptEnabled")
    public void setJavaScriptEnabled(WebView webView, boolean z) {
        webView.getSettings().setJavaScriptEnabled(z);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @com.facebook.react.uimanager.b1.a(name = "androidLayerType")
    public void setLayerType(WebView webView, String str) {
        byte b2;
        int iHashCode = str.hashCode();
        int i = 0;
        if (iHashCode != 116909544) {
            if (iHashCode == 1319330215 && str.equals("software")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals("hardware")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            i = 2;
        } else if (b2 == 1) {
            i = 1;
        }
        webView.setLayerType(i, null);
    }

    @com.facebook.react.uimanager.b1.a(name = "mediaPlaybackRequiresUserAction")
    @TargetApi(17)
    public void setMediaPlaybackRequiresUserAction(WebView webView, boolean z) {
        webView.getSettings().setMediaPlaybackRequiresUserGesture(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "messagingEnabled")
    public void setMessagingEnabled(WebView webView, boolean z) {
        ((f) webView).setMessagingEnabled(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "messagingModuleName")
    public void setMessagingModuleName(WebView webView, String str) {
        ((f) webView).setMessagingModuleName(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "minimumFontSize")
    public void setMinimumFontSize(WebView webView, int i) {
        webView.getSettings().setMinimumFontSize(i);
    }

    @com.facebook.react.uimanager.b1.a(name = "mixedContentMode")
    public void setMixedContentMode(WebView webView, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            if (str == null || ReactScrollViewHelper.OVER_SCROLL_NEVER.equals(str)) {
                webView.getSettings().setMixedContentMode(1);
            } else if (ReactScrollViewHelper.OVER_SCROLL_ALWAYS.equals(str)) {
                webView.getSettings().setMixedContentMode(0);
            } else if ("compatibility".equals(str)) {
                webView.getSettings().setMixedContentMode(2);
            }
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "nestedScrollEnabled")
    public void setNestedScrollEnabled(WebView webView, boolean z) {
        ((f) webView).setNestedScrollEnabled(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "onContentSizeChange")
    public void setOnContentSizeChange(WebView webView, boolean z) {
        ((f) webView).setSendContentSizeChangeEvents(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "onScroll")
    public void setOnScroll(WebView webView, boolean z) {
        ((f) webView).setHasScrollEvent(z);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    @com.facebook.react.uimanager.b1.a(name = "overScrollMode")
    public void setOverScrollMode(WebView webView, String str) {
        byte b2;
        Integer num;
        int iHashCode = str.hashCode();
        if (iHashCode != -1414557169) {
            if (iHashCode != 104712844) {
                if (iHashCode == 951530617 && str.equals("content")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (str.equals(ReactScrollViewHelper.OVER_SCROLL_NEVER)) {
                b2 = 0;
            } else {
                b2 = -1;
            }
        } else if (str.equals(ReactScrollViewHelper.OVER_SCROLL_ALWAYS)) {
            b2 = 2;
        } else {
            b2 = -1;
        }
        if (b2 != 0) {
            num = b2 != 1 ? 0 : 1;
        } else {
            num = 2;
        }
        webView.setOverScrollMode(num.intValue());
    }

    @com.facebook.react.uimanager.b1.a(name = "saveFormDataDisabled")
    public void setSaveFormDataDisabled(WebView webView, boolean z) {
        webView.getSettings().setSaveFormData(!z);
    }

    @com.facebook.react.uimanager.b1.a(name = "scalesPageToFit")
    public void setScalesPageToFit(WebView webView, boolean z) {
        webView.getSettings().setLoadWithOverviewMode(z);
        webView.getSettings().setUseWideViewPort(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "showsHorizontalScrollIndicator")
    public void setShowsHorizontalScrollIndicator(WebView webView, boolean z) {
        webView.setHorizontalScrollBarEnabled(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "showsVerticalScrollIndicator")
    public void setShowsVerticalScrollIndicator(WebView webView, boolean z) {
        webView.setVerticalScrollBarEnabled(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "source")
    public void setSource(WebView webView, ReadableMap readableMap) {
        if (readableMap != null) {
            if (readableMap.hasKey("html")) {
                webView.loadDataWithBaseURL(readableMap.hasKey("baseUrl") ? readableMap.getString("baseUrl") : "", readableMap.getString("html"), HTML_MIME_TYPE, HTML_ENCODING, null);
                return;
            }
            if (readableMap.hasKey("uri")) {
                String string = readableMap.getString("uri");
                String url = webView.getUrl();
                if (url == null || !url.equals(string)) {
                    if (readableMap.hasKey("method") && readableMap.getString("method").equalsIgnoreCase(HTTP_METHOD_POST)) {
                        byte[] bytes = null;
                        if (readableMap.hasKey("body")) {
                            String string2 = readableMap.getString("body");
                            try {
                                bytes = string2.getBytes(HTML_ENCODING);
                            } catch (UnsupportedEncodingException unused) {
                                bytes = string2.getBytes();
                            }
                        }
                        if (bytes == null) {
                            bytes = new byte[0];
                        }
                        webView.postUrl(string, bytes);
                        return;
                    }
                    HashMap map = new HashMap();
                    if (readableMap.hasKey("headers")) {
                        ReadableMap map2 = readableMap.getMap("headers");
                        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map2.keySetIterator();
                        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                            if (!"user-agent".equals(strNextKey.toLowerCase(Locale.ENGLISH))) {
                                map.put(strNextKey, map2.getString(strNextKey));
                            } else if (webView.getSettings() != null) {
                                webView.getSettings().setUserAgentString(map2.getString(strNextKey));
                            }
                        }
                    }
                    webView.loadUrl(string, map);
                    return;
                }
                return;
            }
        }
        webView.loadUrl(BLANK_URL);
    }

    @com.facebook.react.uimanager.b1.a(name = "setSupportMultipleWindows")
    public void setSupportMultipleWindows(WebView webView, boolean z) {
        webView.getSettings().setSupportMultipleWindows(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "textZoom")
    public void setTextZoom(WebView webView, int i) {
        webView.getSettings().setTextZoom(i);
    }

    @com.facebook.react.uimanager.b1.a(name = "thirdPartyCookiesEnabled")
    public void setThirdPartyCookiesEnabled(WebView webView, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, z);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "urlPrefixesForDefaultIntent")
    public void setUrlPrefixesForDefaultIntent(WebView webView, ReadableArray readableArray) {
        g rNCWebViewClient = ((f) webView).getRNCWebViewClient();
        if (rNCWebViewClient == null || readableArray == null) {
            return;
        }
        rNCWebViewClient.f(readableArray);
    }

    @com.facebook.react.uimanager.b1.a(name = "userAgent")
    public void setUserAgent(WebView webView, String str) {
        if (str != null) {
            this.mUserAgent = str;
        } else {
            this.mUserAgent = null;
        }
        setUserAgentString(webView);
    }

    protected void setUserAgentString(WebView webView) {
        if (this.mUserAgent != null) {
            webView.getSettings().setUserAgentString(this.mUserAgent);
        } else if (this.mUserAgentWithApplicationName != null) {
            webView.getSettings().setUserAgentString(this.mUserAgentWithApplicationName);
        } else if (Build.VERSION.SDK_INT >= 17) {
            webView.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(webView.getContext()));
        }
    }

    protected void setupWebChromeClient(ReactContext reactContext, WebView webView) {
        Activity currentActivity = reactContext.getCurrentActivity();
        if (this.mAllowsFullscreenVideo && currentActivity != null) {
            c cVar = new c(this, reactContext, webView, currentActivity, currentActivity.getRequestedOrientation());
            this.mWebChromeClient = cVar;
            webView.setWebChromeClient(cVar);
        } else {
            e eVar = this.mWebChromeClient;
            if (eVar != null) {
                eVar.onHideCustomView();
            }
            d dVar = new d(this, reactContext, webView);
            this.mWebChromeClient = dVar;
            webView.setWebChromeClient(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(g0 g0Var, WebView webView) {
        webView.setWebViewClient(new g());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    @TargetApi(21)
    public WebView createViewInstance(g0 g0Var) {
        f fVarCreateRNCWebViewInstance = createRNCWebViewInstance(g0Var);
        setupWebChromeClient(g0Var, fVarCreateRNCWebViewInstance);
        g0Var.addLifecycleEventListener(fVarCreateRNCWebViewInstance);
        this.mWebViewConfig.a(fVarCreateRNCWebViewInstance);
        WebSettings settings = fVarCreateRNCWebViewInstance.getSettings();
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(false);
            setAllowUniversalAccessFromFileURLs(fVarCreateRNCWebViewInstance, false);
        }
        setMixedContentMode(fVarCreateRNCWebViewInstance, ReactScrollViewHelper.OVER_SCROLL_NEVER);
        fVarCreateRNCWebViewInstance.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        fVarCreateRNCWebViewInstance.setDownloadListener(new b(this, fVarCreateRNCWebViewInstance, g0Var));
        return fVarCreateRNCWebViewInstance;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(WebView webView) {
        super.onDropViewInstance(webView);
        g0 g0Var = (g0) webView.getContext();
        f fVar = (f) webView;
        g0Var.removeLifecycleEventListener(fVar);
        fVar.c();
        this.mWebChromeClient = null;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(WebView webView, int i, ReadableArray readableArray) {
        boolean z = false;
        switch (i) {
            case 1:
                webView.goBack();
                return;
            case 2:
                webView.goForward();
                return;
            case 3:
                webView.reload();
                return;
            case 4:
                webView.stopLoading();
                return;
            case 5:
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Labels.Device.DATA, readableArray.getString(0));
                    ((f) webView).g("(function () {var event;var data = " + jSONObject.toString() + ";try {event = new MessageEvent('message', data);} catch (e) {event = document.createEvent('MessageEvent');event.initMessageEvent('message', true, true, data.data, data.origin, data.lastEventId, data.source);}document.dispatchEvent(event);})();");
                    return;
                } catch (JSONException e2) {
                    throw new RuntimeException(e2);
                }
            case 6:
                ((f) webView).g(readableArray.getString(0));
                return;
            case 7:
                if (readableArray == null) {
                    throw new RuntimeException("Arguments for loading an url are null!");
                }
                ((f) webView).k.b(false);
                webView.loadUrl(readableArray.getString(0));
                return;
            case 8:
                webView.requestFocus();
                return;
            default:
                switch (i) {
                    case COMMAND_CLEAR_FORM_DATA /* 1000 */:
                        webView.clearFormData();
                        return;
                    case COMMAND_CLEAR_CACHE /* 1001 */:
                        if (readableArray != null && readableArray.getBoolean(0)) {
                            z = true;
                        }
                        webView.clearCache(z);
                        return;
                    case COMMAND_CLEAR_HISTORY /* 1002 */:
                        webView.clearHistory();
                        return;
                    default:
                        return;
                }
        }
    }

    public RNCWebViewManager(com.reactnativecommunity.webview.d dVar) {
        this.mWebChromeClient = null;
        this.mAllowsFullscreenVideo = false;
        this.mUserAgent = null;
        this.mUserAgentWithApplicationName = null;
        this.mWebViewConfig = dVar;
    }

    protected static class g extends WebViewClient {
        protected boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected f.b f5126b = null;
        protected String c = null;
        protected com.reactnativecommunity.webview.b d = null;

        protected g() {
        }

        protected WritableMap a(WebView webView, String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("target", webView.getId());
            writableMapCreateMap.putString(PaymentConstants.URL, str);
            writableMapCreateMap.putBoolean("loading", (this.a || webView.getProgress() == 100) ? false : true);
            writableMapCreateMap.putString("title", webView.getTitle());
            writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
            writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
            return writableMapCreateMap;
        }

        protected void b(WebView webView, String str) {
            ((f) webView).f(webView, new com.reactnativecommunity.webview.e.c(webView.getId(), a(webView, str)));
        }

        public void c(com.reactnativecommunity.webview.b bVar) {
            this.d = bVar;
        }

        public void d(String str) {
            this.c = str;
        }

        public void e(f.b bVar) {
            this.f5126b = bVar;
        }

        public void f(ReadableArray readableArray) {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (this.a) {
                return;
            }
            ((f) webView).a();
            b(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            this.a = false;
            f fVar = (f) webView;
            fVar.b();
            fVar.f(webView, new com.reactnativecommunity.webview.e.e(webView.getId(), a(webView, str)));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            String str3 = this.c;
            if (str3 != null && str2.equals(str3) && i == -1 && str.equals("net::ERR_FAILED")) {
                d(null);
                return;
            }
            super.onReceivedError(webView, i, str, str2);
            this.a = true;
            b(webView, str2);
            WritableMap writableMapA = a(webView, str2);
            writableMapA.putDouble("code", i);
            writableMapA.putString("description", str);
            ((f) webView).f(webView, new com.reactnativecommunity.webview.e.b(webView.getId(), writableMapA));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            com.reactnativecommunity.webview.b bVar = this.d;
            if (bVar != null) {
                httpAuthHandler.proceed(bVar.a, bVar.f5128b);
            } else {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                WritableMap writableMapA = a(webView, webResourceRequest.getUrl().toString());
                writableMapA.putInt("statusCode", webResourceResponse.getStatusCode());
                writableMapA.putString("description", webResourceResponse.getReasonPhrase());
                ((f) webView).f(webView, new com.reactnativecommunity.webview.e.a(webView.getId(), writableMapA));
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            String str;
            String url = webView.getUrl();
            String url2 = sslError.getUrl();
            sslErrorHandler.cancel();
            if (!url.equalsIgnoreCase(url2)) {
                Log.w(RNCWebViewManager.TAG, "Resource blocked from loading due to SSL error. Blocked URL: " + url2);
                return;
            }
            int primaryError = sslError.getPrimaryError();
            if (primaryError == 0) {
                str = "The certificate is not yet valid";
            } else if (primaryError == 1) {
                str = "The certificate has expired";
            } else if (primaryError == 2) {
                str = "Hostname mismatch";
            } else if (primaryError == 3) {
                str = "The certificate authority is not trusted";
            } else if (primaryError != 4) {
                str = primaryError != 5 ? "Unknown SSL Error" : "A generic error occurred";
            } else {
                str = "The date of the certificate is invalid";
            }
            onReceivedError(webView, primaryError, "SSL error: " + str, url2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return false;
            }
            super.onRenderProcessGone(webView, renderProcessGoneDetail);
            if (renderProcessGoneDetail.didCrash()) {
                Log.e(RNCWebViewManager.TAG, "The WebView rendering process crashed.");
            } else {
                Log.w(RNCWebViewManager.TAG, "The WebView rendering process was killed by the system.");
            }
            if (webView == null) {
                return true;
            }
            WritableMap writableMapA = a(webView, webView.getUrl());
            writableMapA.putBoolean("didCrash", renderProcessGoneDetail.didCrash());
            ((f) webView).f(webView, new com.reactnativecommunity.webview.e.g(webView.getId(), writableMapA));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            f fVar = (f) webView;
            if ((((ReactContext) webView.getContext()).getJavaScriptContextHolder().get() == 0) || fVar.f == null) {
                p1.b.d.d.a.F(RNCWebViewManager.TAG, "Couldn't use blocking synchronous call for onShouldStartLoadWithRequest due to debugging or missing Catalyst instance, falling back to old event-and-load.");
                this.f5126b.b(true);
                fVar.f(webView, new h(webView.getId(), a(webView, str)));
                return true;
            }
            androidx.core.util.d<Integer, AtomicReference<RNCWebViewModule.ShouldOverrideUrlLoadingLock.ShouldOverrideCallbackState>> dVarB = RNCWebViewModule.shouldOverrideUrlLoadingLock.b();
            int iIntValue = dVarB.a.intValue();
            AtomicReference<RNCWebViewModule.ShouldOverrideUrlLoadingLock.ShouldOverrideCallbackState> atomicReference = dVarB.f1255b;
            WritableMap writableMapA = a(webView, str);
            writableMapA.putInt("lockIdentifier", iIntValue);
            fVar.i("onShouldStartLoadWithRequest", writableMapA);
            try {
                synchronized (atomicReference) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    while (atomicReference.get() == RNCWebViewModule.ShouldOverrideUrlLoadingLock.ShouldOverrideCallbackState.UNDECIDED) {
                        if (SystemClock.elapsedRealtime() - jElapsedRealtime > 250) {
                            p1.b.d.d.a.F(RNCWebViewManager.TAG, "Did not receive response to shouldOverrideUrlLoading in time, defaulting to allow loading.");
                            RNCWebViewModule.shouldOverrideUrlLoadingLock.c(Integer.valueOf(iIntValue));
                            return false;
                        }
                        atomicReference.wait(250L);
                    }
                    boolean z = atomicReference.get() == RNCWebViewModule.ShouldOverrideUrlLoadingLock.ShouldOverrideCallbackState.SHOULD_OVERRIDE;
                    RNCWebViewModule.shouldOverrideUrlLoadingLock.c(Integer.valueOf(iIntValue));
                    return z;
                }
            } catch (InterruptedException e2) {
                p1.b.d.d.a.j(RNCWebViewManager.TAG, "shouldOverrideUrlLoading was interrupted while waiting for result.", e2);
                RNCWebViewModule.shouldOverrideUrlLoadingLock.c(Integer.valueOf(iIntValue));
                return false;
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
        }
    }
}
