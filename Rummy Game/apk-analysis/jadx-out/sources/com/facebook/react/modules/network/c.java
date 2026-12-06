package com.facebook.react.modules.network;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactContext;
import java.net.CookieHandler;
import java.net.URI;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ForwardingCookieHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends CookieHandler {
    private final C0195c a = new C0195c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReactContext f3082b;
    private CookieManager c;

    /* JADX INFO: compiled from: ForwardingCookieHandler.java */
    class a implements ValueCallback<Boolean> {
        final /* synthetic */ Callback a;

        a(Callback callback) {
            this.a = callback;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(Boolean bool) {
            c.this.a.c();
            this.a.invoke(bool);
        }
    }

    /* JADX INFO: compiled from: ForwardingCookieHandler.java */
    class b extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ Runnable a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c cVar, ReactContext reactContext, Runnable runnable) {
            super(reactContext);
            this.a = runnable;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            this.a.run();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.network.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ForwardingCookieHandler.java */
    private class C0195c {
        private final Handler a;

        /* JADX INFO: renamed from: com.facebook.react.modules.network.c$c$a */
        /* JADX INFO: compiled from: ForwardingCookieHandler.java */
        class a implements Handler.Callback {
            a(c cVar) {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 1) {
                    return false;
                }
                C0195c.this.d();
                return true;
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.modules.network.c$c$b */
        /* JADX INFO: compiled from: ForwardingCookieHandler.java */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() throws Exception {
                C0195c.this.b();
            }
        }

        public C0195c() {
            this.a = new Handler(Looper.getMainLooper(), new a(c.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @TargetApi(21)
        public void b() throws Exception {
            CookieManager cookieManagerI = c.this.i();
            if (cookieManagerI != null) {
                cookieManagerI.flush();
            }
        }

        public void c() {
        }

        public void d() {
            this.a.removeMessages(1);
            c.this.l(new b());
        }
    }

    public c(ReactContext reactContext) {
        this.f3082b = reactContext;
    }

    @TargetApi(21)
    private void d(String str, String str2) throws Exception {
        CookieManager cookieManagerI = i();
        if (cookieManagerI != null) {
            cookieManagerI.setCookie(str, str2, null);
        }
    }

    @TargetApi(21)
    private void g(Callback callback) throws Exception {
        CookieManager cookieManagerI = i();
        if (cookieManagerI != null) {
            cookieManagerI.removeAllCookies(new a(callback));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CookieManager i() throws Exception {
        if (this.c == null) {
            k(this.f3082b);
            try {
                this.c = CookieManager.getInstance();
            } catch (IllegalArgumentException unused) {
                return null;
            } catch (Exception e2) {
                if (e2.getMessage() == null || !e2.getClass().getCanonicalName().equals("android.webkit.WebViewFactory.MissingWebViewPackageException")) {
                    throw e2;
                }
                return null;
            }
        }
        return this.c;
    }

    private static boolean j(String str) {
        return str.equalsIgnoreCase("Set-cookie") || str.equalsIgnoreCase("Set-cookie2");
    }

    private static void k(Context context) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Runnable runnable) {
        new b(this, this.f3082b, runnable).execute(new Void[0]);
    }

    public void e(String str, List<String> list) throws Exception {
        CookieManager cookieManagerI = i();
        if (cookieManagerI == null) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            d(str, it.next());
        }
        cookieManagerI.flush();
        this.a.c();
    }

    public void f(Callback callback) throws Exception {
        g(callback);
    }

    @Override // java.net.CookieHandler
    public Map<String, List<String>> get(URI uri, Map<String, List<String>> map) throws Exception {
        CookieManager cookieManagerI = i();
        if (cookieManagerI == null) {
            return Collections.emptyMap();
        }
        String cookie = cookieManagerI.getCookie(uri.toString());
        return TextUtils.isEmpty(cookie) ? Collections.emptyMap() : Collections.singletonMap("Cookie", Collections.singletonList(cookie));
    }

    public void h() {
    }

    @Override // java.net.CookieHandler
    public void put(URI uri, Map<String, List<String>> map) throws Exception {
        String string = uri.toString();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null && j(key)) {
                e(string, entry.getValue());
            }
        }
    }
}
