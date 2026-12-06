package com.facebook.react;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSIModulePackage;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.NativeModuleCallExceptionHandler;
import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.uimanager.l0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ReactInstanceManagerBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3040b;
    private JSBundleLoader c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NotThreadSafeBridgeIdleDebugListener f3041e;
    private Application f;
    private boolean g;
    private LifecycleState h;
    private l0 i;
    private NativeModuleCallExceptionHandler j;
    private Activity k;
    private com.facebook.react.modules.core.b l;
    private com.facebook.react.devsupport.g m;
    private boolean n;
    private com.facebook.react.devsupport.interfaces.a o;
    private JavaScriptExecutorFactory p;
    private JSIModulePackage s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Map<String, Object> f3042t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private r.a f3043u;
    private final List<o> a = new ArrayList();
    private int q = 1;
    private int r = -1;

    l() {
    }

    private JavaScriptExecutorFactory c(String str, String str2, Context context) {
        return new com.facebook.v8.reactexecutor.a();
    }

    public l a(o oVar) {
        this.a.add(oVar);
        return this;
    }

    public k b() {
        String str;
        com.facebook.infer.annotation.a.d(this.f, "Application property has not been set with this builder");
        if (this.h == LifecycleState.RESUMED) {
            com.facebook.infer.annotation.a.d(this.k, "Activity needs to be set if initial lifecycle state is resumed");
        }
        boolean z = true;
        com.facebook.infer.annotation.a.b((!this.g && this.f3040b == null && this.c == null) ? false : true, "JS Bundle File or Asset URL has to be provided when dev support is disabled");
        if (this.d == null && this.f3040b == null && this.c == null) {
            z = false;
        }
        com.facebook.infer.annotation.a.b(z, "Either MainModulePath or JS Bundle File needs to be provided");
        if (this.i == null) {
            this.i = new l0();
        }
        String packageName = this.f.getPackageName();
        String strA = com.facebook.react.modules.systeminfo.a.a();
        Application application = this.f;
        Activity activity = this.k;
        com.facebook.react.modules.core.b bVar = this.l;
        JavaScriptExecutorFactory javaScriptExecutorFactory = this.p;
        JavaScriptExecutorFactory javaScriptExecutorFactoryC = javaScriptExecutorFactory == null ? c(packageName, strA, application.getApplicationContext()) : javaScriptExecutorFactory;
        JSBundleLoader jSBundleLoaderCreateAssetLoader = (this.c != null || (str = this.f3040b) == null) ? this.c : JSBundleLoader.createAssetLoader(this.f, str, false);
        String str2 = this.d;
        List<o> list = this.a;
        boolean z2 = this.g;
        NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener = this.f3041e;
        LifecycleState lifecycleState = this.h;
        com.facebook.infer.annotation.a.d(lifecycleState, "Initial lifecycle state was not set");
        return new k(application, activity, bVar, javaScriptExecutorFactoryC, jSBundleLoaderCreateAssetLoader, str2, list, z2, notThreadSafeBridgeIdleDebugListener, lifecycleState, this.i, this.j, this.m, this.n, this.o, this.q, this.r, this.s, this.f3042t, this.f3043u);
    }

    public l d(Application application) {
        this.f = application;
        return this;
    }

    public l e(String str) {
        String str2;
        if (str == null) {
            str2 = null;
        } else {
            str2 = "assets://" + str;
        }
        this.f3040b = str2;
        this.c = null;
        return this;
    }

    public l f(LifecycleState lifecycleState) {
        this.h = lifecycleState;
        return this;
    }

    public l g(String str) {
        if (!str.startsWith("assets://")) {
            h(JSBundleLoader.createFileLoader(str));
            return this;
        }
        this.f3040b = str;
        this.c = null;
        return this;
    }

    public l h(JSBundleLoader jSBundleLoader) {
        this.c = jSBundleLoader;
        this.f3040b = null;
        return this;
    }

    public l i(JSIModulePackage jSIModulePackage) {
        this.s = jSIModulePackage;
        return this;
    }

    public l j(String str) {
        this.d = str;
        return this;
    }

    public l k(JavaScriptExecutorFactory javaScriptExecutorFactory) {
        this.p = javaScriptExecutorFactory;
        return this;
    }

    public l l(r.a aVar) {
        this.f3043u = aVar;
        return this;
    }

    public l m(com.facebook.react.devsupport.g gVar) {
        this.m = gVar;
        return this;
    }

    public l n(l0 l0Var) {
        this.i = l0Var;
        return this;
    }

    public l o(boolean z) {
        this.g = z;
        return this;
    }
}
