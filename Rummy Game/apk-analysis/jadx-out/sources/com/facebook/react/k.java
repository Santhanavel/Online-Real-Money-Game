package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.w;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.CatalystInstanceImpl;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSIModulePackage;
import com.facebook.react.bridge.JSIModuleType;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.NativeModuleCallExceptionHandler;
import com.facebook.react.bridge.NativeModuleRegistry;
import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.modules.fabric.ReactFabric;
import com.facebook.react.turbomodule.core.TurboModuleManager;
import com.facebook.react.uimanager.ComponentNameResolverManager;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.l0;
import com.facebook.react.uimanager.m0;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import com.facebook.soloader.SoLoader;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ReactInstanceManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    private static final String y = "k";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile LifecycleState f3028b;
    private C0188k c;
    private volatile Thread d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JavaScriptExecutorFactory f3029e;
    private final String g;
    private final List<o> h;
    private final com.facebook.react.devsupport.interfaces.d i;
    private final boolean j;
    private final NotThreadSafeBridgeIdleDebugListener k;
    private volatile ReactContext m;
    private final JSBundleLoader mBundleLoader;
    private final Context n;
    private com.facebook.react.modules.core.b o;
    private Activity p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.facebook.react.d f3030t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final NativeModuleCallExceptionHandler f3031u;
    private final JSIModulePackage v;
    private final r.a w;
    private List<ViewManager> x;
    private final Set<com.facebook.react.uimanager.u> a = Collections.synchronizedSet(new HashSet());
    private List<String> f = null;
    private final Object l = new Object();
    private final Collection<l> q = Collections.synchronizedList(new ArrayList());
    private volatile boolean r = false;
    private volatile Boolean s = Boolean.FALSE;

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class a {
        a(k kVar) {
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class b implements com.facebook.react.modules.core.b {
        b() {
        }

        @Override // com.facebook.react.modules.core.b
        public void invokeDefaultOnBackPressed() {
            k.this.E();
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class c implements com.facebook.react.devsupport.f {
        c(k kVar) {
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class d implements com.facebook.react.devsupport.interfaces.e {
        final /* synthetic */ com.facebook.react.modules.debug.c.a a;

        /* JADX INFO: compiled from: ReactInstanceManager.java */
        class a implements Runnable {
            final /* synthetic */ boolean a;

            a(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a) {
                    k.this.i.i();
                } else if (k.this.i.s() && !d.this.a.c()) {
                    k.this.S();
                } else {
                    d.this.a.a(false);
                    k.this.Z();
                }
            }
        }

        d(com.facebook.react.modules.debug.c.a aVar) {
            this.a = aVar;
        }

        @Override // com.facebook.react.devsupport.interfaces.e
        public void a(boolean z) {
            UiThreadUtil.runOnUiThread(new a(z));
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class e implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;

        e(View view) {
            this.a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.a.removeOnAttachStateChangeListener(this);
            k.this.i.k(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class f implements Runnable {
        final /* synthetic */ C0188k a;

        /* JADX INFO: compiled from: ReactInstanceManager.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (k.this.c != null) {
                    k kVar = k.this;
                    kVar.c0(kVar.c);
                    k.this.c = null;
                }
            }
        }

        /* JADX INFO: compiled from: ReactInstanceManager.java */
        class b implements Runnable {
            final /* synthetic */ ReactApplicationContext a;

            b(ReactApplicationContext reactApplicationContext) {
                this.a = reactApplicationContext;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    k.this.d0(this.a);
                } catch (Exception e2) {
                    p1.b.d.d.a.j("ReactNative", "ReactInstanceManager caught exception in setupReactContext", e2);
                    k.this.i.handleException(e2);
                }
            }
        }

        f(C0188k c0188k) {
            this.a = c0188k;
        }

        @Override // java.lang.Runnable
        public void run() {
            ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_END);
            synchronized (k.this.s) {
                while (k.this.s.booleanValue()) {
                    try {
                        k.this.s.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            k.this.r = true;
            try {
                Process.setThreadPriority(-4);
                ReactMarker.logMarker(ReactMarkerConstants.VM_INIT);
                ReactApplicationContext reactApplicationContextS = k.this.s(this.a.b().create(), this.a.a());
                k.this.d = null;
                ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_START);
                a aVar = new a();
                reactApplicationContextS.runOnNativeModulesQueueThread(new b(reactApplicationContextS));
                UiThreadUtil.runOnUiThread(aVar);
            } catch (Exception e2) {
                k.this.i.handleException(e2);
            }
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class g implements Runnable {
        final /* synthetic */ l[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f3037b;

        g(k kVar, l[] lVarArr, ReactApplicationContext reactApplicationContext) {
            this.a = lVarArr;
            this.f3037b = reactApplicationContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (l lVar : this.a) {
                if (lVar != null) {
                    lVar.onReactContextInitialized(this.f3037b);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class h implements Runnable {
        h(k kVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(0);
            ReactMarker.logMarker(ReactMarkerConstants.CHANGE_THREAD_PRIORITY, "js_default");
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class i implements Runnable {
        i(k kVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(0);
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class j implements Runnable {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.facebook.react.uimanager.u f3038b;

        j(k kVar, int i, com.facebook.react.uimanager.u uVar) {
            this.a = i;
            this.f3038b = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Systrace.e(0L, "pre_rootView.onAttachedToReactInstance", this.a);
            this.f3038b.a(101);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.k$k, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReactInstanceManager.java */
    private class C0188k {
        private final JavaScriptExecutorFactory a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JSBundleLoader f3039b;

        public C0188k(k kVar, JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
            com.facebook.infer.annotation.a.c(javaScriptExecutorFactory);
            this.a = javaScriptExecutorFactory;
            com.facebook.infer.annotation.a.c(jSBundleLoader);
            this.f3039b = jSBundleLoader;
        }

        public JSBundleLoader a() {
            return this.f3039b;
        }

        public JavaScriptExecutorFactory b() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    public interface l {
        void onReactContextInitialized(ReactContext reactContext);
    }

    k(Context context, Activity activity, com.facebook.react.modules.core.b bVar, JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader, String str, List<o> list, boolean z, NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener, LifecycleState lifecycleState, l0 l0Var, NativeModuleCallExceptionHandler nativeModuleCallExceptionHandler, com.facebook.react.devsupport.g gVar, boolean z2, com.facebook.react.devsupport.interfaces.a aVar, int i2, int i3, JSIModulePackage jSIModulePackage, Map<String, Object> map, r.a aVar2) {
        p1.b.d.d.a.b(y, "ReactInstanceManager.ctor()");
        D(context);
        com.facebook.react.uimanager.c.h(context);
        this.n = context;
        this.p = activity;
        this.o = bVar;
        this.f3029e = javaScriptExecutorFactory;
        this.mBundleLoader = jSBundleLoader;
        this.g = str;
        this.h = new ArrayList();
        this.j = z;
        Systrace.c(0L, "ReactInstanceManager.initDevSupportManager");
        this.i = com.facebook.react.devsupport.b.a(context, r(), this.g, z, gVar, aVar, i2, map);
        Systrace.g(0L);
        this.k = notThreadSafeBridgeIdleDebugListener;
        this.f3028b = lifecycleState;
        this.f3030t = new com.facebook.react.d(context);
        this.f3031u = nativeModuleCallExceptionHandler;
        this.w = aVar2;
        synchronized (this.h) {
            p1.b.e.b.c.a().c(p1.b.e.c.a.a, "RNCore: Use Split Packages");
            this.h.add(new com.facebook.react.a(this, new b(), l0Var, z2, i3));
            if (this.j) {
                this.h.add(new com.facebook.react.b());
            }
            this.h.addAll(list);
        }
        this.v = jSIModulePackage;
        ReactChoreographer.j();
        if (this.j) {
            this.i.r();
        }
    }

    static void D(Context context) {
        SoLoader.f(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        UiThreadUtil.assertOnUiThread();
        com.facebook.react.modules.core.b bVar = this.o;
        if (bVar != null) {
            bVar.invokeDefaultOnBackPressed();
        }
    }

    private void F() {
        p1.b.d.d.a.d(y, "ReactInstanceManager.destroy called", new RuntimeException("ReactInstanceManager.destroy called"));
    }

    private synchronized void G() {
        if (this.f3028b == LifecycleState.RESUMED) {
            J(true);
        }
    }

    private synchronized void H() {
        ReactContext reactContextY = y();
        if (reactContextY != null) {
            if (this.f3028b == LifecycleState.RESUMED) {
                reactContextY.onHostPause();
                this.f3028b = LifecycleState.BEFORE_RESUME;
            }
            if (this.f3028b == LifecycleState.BEFORE_RESUME) {
                reactContextY.onHostDestroy();
            }
        }
        this.f3028b = LifecycleState.BEFORE_CREATE;
    }

    private synchronized void I() {
        ReactContext reactContextY = y();
        if (reactContextY != null) {
            if (this.f3028b == LifecycleState.BEFORE_CREATE) {
                reactContextY.onHostResume(this.p);
                reactContextY.onHostPause();
            } else if (this.f3028b == LifecycleState.RESUMED) {
                reactContextY.onHostPause();
            }
        }
        this.f3028b = LifecycleState.BEFORE_RESUME;
    }

    private synchronized void J(boolean z) {
        ReactContext reactContextY = y();
        if (reactContextY != null && (z || this.f3028b == LifecycleState.BEFORE_RESUME || this.f3028b == LifecycleState.BEFORE_CREATE)) {
            reactContextY.onHostResume(this.p);
        }
        this.f3028b = LifecycleState.RESUMED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager.onJSBundleLoadedFromServer()");
        Y(this.f3029e, JSBundleLoader.createCachedBundleFromNetworkLoader(this.i.l(), this.i.b()));
    }

    private void V(o oVar, com.facebook.react.e eVar) {
        com.facebook.systrace.a.b bVarA = com.facebook.systrace.a.a(0L, "processPackage");
        bVarA.b("className", oVar.getClass().getSimpleName());
        bVarA.c();
        boolean z = oVar instanceof q;
        if (z) {
            ((q) oVar).a();
        }
        eVar.b(oVar);
        if (z) {
            ((q) oVar).b();
        }
        com.facebook.systrace.a.b(0L).c();
    }

    private NativeModuleRegistry W(ReactApplicationContext reactApplicationContext, List<o> list, boolean z) {
        com.facebook.react.e eVar = new com.facebook.react.e(reactApplicationContext, this);
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_PACKAGES_START);
        synchronized (this.h) {
            try {
                Iterator<o> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        o next = it.next();
                        if (!z || !this.h.contains(next)) {
                            Systrace.c(0L, "createAndProcessCustomReactPackage");
                            if (z) {
                                try {
                                    this.h.add(next);
                                } catch (Throwable th) {
                                    Systrace.g(0L);
                                    throw th;
                                }
                            }
                            V(next, eVar);
                            Systrace.g(0L);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_PACKAGES_END);
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_START);
        Systrace.c(0L, "buildNativeModuleRegistry");
        try {
            return eVar.a();
        } finally {
            Systrace.g(0L);
            ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_END);
        }
    }

    private void Y(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        C0188k c0188k = new C0188k(this, javaScriptExecutorFactory, jSBundleLoader);
        if (this.d == null) {
            c0(c0188k);
        } else {
            this.c = c0188k;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        p1.b.d.d.a.b(y, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
        p1.b.e.b.c.a().c(p1.b.e.c.a.a, "RNCore: load from BundleLoader");
        Y(this.f3029e, this.mBundleLoader);
    }

    private void a0() {
        p1.b.d.d.a.b(y, "ReactInstanceManager.recreateReactContextInBackgroundInner()");
        p1.b.e.b.c.a().c(p1.b.e.c.a.a, "RNCore: recreateReactContextInBackground");
        UiThreadUtil.assertOnUiThread();
        if (this.j && this.g != null) {
            com.facebook.react.modules.debug.c.a aVarP = this.i.p();
            if (!Systrace.h(0L)) {
                if (this.mBundleLoader == null) {
                    this.i.i();
                    return;
                } else {
                    this.i.w(new d(aVarP));
                    return;
                }
            }
        }
        Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(C0188k c0188k) {
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager.runCreateReactContextOnNewThread()");
        UiThreadUtil.assertOnUiThread();
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_START);
        synchronized (this.a) {
            synchronized (this.l) {
                if (this.m != null) {
                    f0(this.m);
                    this.m = null;
                }
            }
        }
        this.d = new Thread(null, new f(c0188k), "create_react_context");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_START);
        this.d.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(ReactApplicationContext reactApplicationContext) {
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager.setupReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_START);
        Systrace.c(0L, "setupReactContext");
        synchronized (this.a) {
            synchronized (this.l) {
                com.facebook.infer.annotation.a.c(reactApplicationContext);
                this.m = reactApplicationContext;
            }
            CatalystInstance catalystInstance = reactApplicationContext.getCatalystInstance();
            com.facebook.infer.annotation.a.c(catalystInstance);
            CatalystInstance catalystInstance2 = catalystInstance;
            catalystInstance2.initialize();
            this.i.h(reactApplicationContext);
            this.f3030t.a(catalystInstance2);
            G();
            ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_START);
            for (com.facebook.react.uimanager.u uVar : this.a) {
                if (uVar.getState().compareAndSet(0, 1)) {
                    o(uVar);
                }
            }
            ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_END);
        }
        UiThreadUtil.runOnUiThread(new g(this, (l[]) this.q.toArray(new l[this.q.size()]), reactApplicationContext));
        Systrace.g(0L);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_END);
        reactApplicationContext.runOnJSQueueThread(new h(this));
        reactApplicationContext.runOnNativeModulesQueueThread(new i(this));
    }

    private void f0(ReactContext reactContext) {
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager.tearDownReactContext()");
        UiThreadUtil.assertOnUiThread();
        if (this.f3028b == LifecycleState.RESUMED) {
            reactContext.onHostPause();
        }
        synchronized (this.a) {
            Iterator<com.facebook.react.uimanager.u> it = this.a.iterator();
            while (it.hasNext()) {
                q(it.next());
            }
        }
        this.f3030t.d(reactContext.getCatalystInstance());
        reactContext.destroy();
        this.i.u(reactContext);
    }

    private void o(com.facebook.react.uimanager.u uVar) {
        int iAddRootView;
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager.attachRootViewToInstance()");
        Systrace.c(0L, "attachRootViewToInstance");
        UIManager uIManagerF = m0.f(this.m, uVar.getUIManagerType());
        if (uIManagerF == null) {
            throw new IllegalStateException("Unable to attach a rootView to ReactInstance when UIManager is not properly initialized.");
        }
        Bundle appProperties = uVar.getAppProperties();
        if (uVar.getUIManagerType() == 2) {
            iAddRootView = uIManagerF.startSurface(uVar.getRootViewGroup(), uVar.getJSModuleName(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties), uVar.getWidthMeasureSpec(), uVar.getHeightMeasureSpec());
            uVar.setRootViewTag(iAddRootView);
            uVar.setShouldLogContentAppeared(true);
        } else {
            iAddRootView = uIManagerF.addRootView(uVar.getRootViewGroup(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties), uVar.getInitialUITemplate());
            uVar.setRootViewTag(iAddRootView);
            uVar.b();
        }
        Systrace.a(0L, "pre_rootView.onAttachedToReactInstance", iAddRootView);
        UiThreadUtil.runOnUiThread(new j(this, iAddRootView, uVar));
        Systrace.g(0L);
    }

    public static com.facebook.react.l p() {
        return new com.facebook.react.l();
    }

    private void q(com.facebook.react.uimanager.u uVar) {
        UiThreadUtil.assertOnUiThread();
        uVar.getState().compareAndSet(1, 0);
        ViewGroup rootViewGroup = uVar.getRootViewGroup();
        rootViewGroup.removeAllViews();
        rootViewGroup.setId(-1);
    }

    private com.facebook.react.devsupport.f r() {
        return new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ReactApplicationContext s(JavaScriptExecutor javaScriptExecutor, JSBundleLoader jSBundleLoader) {
        r.a aVar;
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager.createReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_REACT_CONTEXT_START, javaScriptExecutor.getName());
        ReactApplicationContext reactApplicationContext = new ReactApplicationContext(this.n);
        NativeModuleCallExceptionHandler nativeModuleCallExceptionHandler = this.f3031u;
        if (nativeModuleCallExceptionHandler == null) {
            nativeModuleCallExceptionHandler = this.i;
        }
        reactApplicationContext.setNativeModuleCallExceptionHandler(nativeModuleCallExceptionHandler);
        CatalystInstanceImpl.Builder nativeModuleCallExceptionHandler2 = new CatalystInstanceImpl.Builder().setReactQueueConfigurationSpec(ReactQueueConfigurationSpec.createDefault()).setJSExecutor(javaScriptExecutor).setRegistry(W(reactApplicationContext, this.h, false)).setJSBundleLoader(jSBundleLoader).setNativeModuleCallExceptionHandler(nativeModuleCallExceptionHandler);
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_START);
        Systrace.c(0L, "createCatalystInstance");
        try {
            CatalystInstance catalystInstanceBuild = nativeModuleCallExceptionHandler2.build();
            Systrace.g(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END);
            reactApplicationContext.initializeWithInstance(catalystInstanceBuild);
            if (com.facebook.react.v.a.a && (aVar = this.w) != null) {
                TurboModuleManager turboModuleManager = new TurboModuleManager(catalystInstanceBuild.getRuntimeExecutor(), aVar.b(this.h).c(reactApplicationContext).a(), catalystInstanceBuild.getJSCallInvokerHolder(), catalystInstanceBuild.getNativeCallInvokerHolder());
                catalystInstanceBuild.setTurboModuleManager(turboModuleManager);
                Iterator<String> it = turboModuleManager.getEagerInitModuleNames().iterator();
                while (it.hasNext()) {
                    turboModuleManager.getModule(it.next());
                }
            }
            JSIModulePackage jSIModulePackage = this.v;
            if (jSIModulePackage != null) {
                catalystInstanceBuild.addJSIModules(jSIModulePackage.getJSIModules(reactApplicationContext, catalystInstanceBuild.getJavaScriptContextHolder()));
            }
            if (com.facebook.react.v.a.f) {
                catalystInstanceBuild.getJSIModule(JSIModuleType.UIManager);
            }
            NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener = this.k;
            if (notThreadSafeBridgeIdleDebugListener != null) {
                catalystInstanceBuild.addBridgeIdleDebugListener(notThreadSafeBridgeIdleDebugListener);
            }
            if (Systrace.h(0L)) {
                catalystInstanceBuild.setGlobalVariable("__RCTProfileIsProfiling", "true");
            }
            if (com.facebook.react.v.a.g) {
                new ComponentNameResolverManager(catalystInstanceBuild.getRuntimeExecutor(), new a(this));
                catalystInstanceBuild.setGlobalVariable("__fbStaticViewConfig", "true");
            }
            ReactMarker.logMarker(ReactMarkerConstants.PRE_RUN_JS_BUNDLE_START);
            Systrace.c(0L, "runJSBundle");
            catalystInstanceBuild.runJSBundle();
            Systrace.g(0L);
            return reactApplicationContext;
        } catch (Throwable th) {
            Systrace.g(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END);
            throw th;
        }
    }

    private void x(com.facebook.react.uimanager.u uVar, CatalystInstance catalystInstance) {
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager.detachViewFromInstance()");
        UiThreadUtil.assertOnUiThread();
        if (uVar.getUIManagerType() == 2) {
            ((ReactFabric) catalystInstance.getJSModule(ReactFabric.class)).unmountComponentAtNode(uVar.getRootViewTag());
        } else {
            ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).unmountApplicationComponentAtRootTag(uVar.getRootViewTag());
        }
    }

    public List<ViewManager> A(ReactApplicationContext reactApplicationContext) {
        List<ViewManager> list;
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_START);
        Systrace.c(0L, "createAllViewManagers");
        try {
            if (this.x == null) {
                synchronized (this.h) {
                    if (this.x == null) {
                        this.x = new ArrayList();
                        Iterator<o> it = this.h.iterator();
                        while (it.hasNext()) {
                            this.x.addAll(it.next().createViewManagers(reactApplicationContext));
                        }
                        list = this.x;
                    } else {
                        list = this.x;
                    }
                }
            } else {
                list = this.x;
            }
            Systrace.g(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
            return list;
        } catch (Throwable th) {
            Systrace.g(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
            throw th;
        }
    }

    public List<String> B() {
        List<String> listB;
        Systrace.c(0L, "ReactInstanceManager.getViewManagerNames");
        if (this.f == null) {
            synchronized (this.l) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) y();
                if (reactApplicationContext != null && reactApplicationContext.hasActiveReactInstance()) {
                    synchronized (this.h) {
                        if (this.f == null) {
                            HashSet hashSet = new HashSet();
                            for (o oVar : this.h) {
                                com.facebook.systrace.a.b bVarA = com.facebook.systrace.a.a(0L, "ReactInstanceManager.getViewManagerName");
                                bVarA.b("Package", oVar.getClass().getSimpleName());
                                bVarA.c();
                                if ((oVar instanceof u) && (listB = ((u) oVar).b(reactApplicationContext)) != null) {
                                    hashSet.addAll(listB);
                                }
                                com.facebook.systrace.a.b(0L).c();
                            }
                            Systrace.g(0L);
                            this.f = new ArrayList(hashSet);
                        }
                    }
                }
                return null;
            }
        }
        return new ArrayList(this.f);
    }

    public boolean C() {
        return this.r;
    }

    public void K(Activity activity, int i2, int i3, Intent intent) {
        ReactContext reactContextY = y();
        if (reactContextY != null) {
            reactContextY.onActivityResult(activity, i2, i3, intent);
        }
    }

    public void L() {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContext = this.m;
        if (reactContext == null) {
            p1.b.d.d.a.F(y, "Instance detached from instance manager");
            E();
        } else {
            DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) reactContext.getNativeModule(DeviceEventManagerModule.class);
            if (deviceEventManagerModule != null) {
                deviceEventManagerModule.emitHardwareBackPressed();
            }
        }
    }

    public void M() {
        UiThreadUtil.assertOnUiThread();
        if (this.j) {
            this.i.k(false);
        }
        H();
        this.p = null;
    }

    public void N(Activity activity) {
        if (activity == this.p) {
            M();
        }
    }

    public void O() {
        UiThreadUtil.assertOnUiThread();
        this.o = null;
        if (this.j) {
            this.i.k(false);
        }
        I();
    }

    public void P(Activity activity) {
        com.facebook.infer.annotation.a.c(this.p);
        com.facebook.infer.annotation.a.b(activity == this.p, "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + this.p.getClass().getSimpleName() + " Paused activity: " + activity.getClass().getSimpleName());
        O();
    }

    public void Q(Activity activity) {
        UiThreadUtil.assertOnUiThread();
        this.p = activity;
        if (this.j) {
            View decorView = activity.getWindow().getDecorView();
            if (w.T(decorView)) {
                this.i.k(true);
            } else {
                decorView.addOnAttachStateChangeListener(new e(decorView));
            }
        }
        J(false);
    }

    public void R(Activity activity, com.facebook.react.modules.core.b bVar) {
        UiThreadUtil.assertOnUiThread();
        this.o = bVar;
        Q(activity);
    }

    public void T(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextY = y();
        if (reactContextY == null) {
            p1.b.d.d.a.F(y, "Instance detached from instance manager");
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextY.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextY.onNewIntent(this.p, intent);
    }

    public void U(boolean z) {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextY = y();
        if (reactContextY != null) {
            reactContextY.onWindowFocusChange(z);
        }
    }

    public void X() {
        com.facebook.infer.annotation.a.b(this.r, "recreateReactContextInBackground should only be called after the initial createReactContextInBackground call.");
        a0();
    }

    public void b0(l lVar) {
        this.q.remove(lVar);
    }

    public void e0() {
        UiThreadUtil.assertOnUiThread();
        this.i.t();
    }

    public void m(l lVar) {
        this.q.add(lVar);
    }

    public void n(com.facebook.react.uimanager.u uVar) {
        UiThreadUtil.assertOnUiThread();
        if (this.a.add(uVar)) {
            q(uVar);
        }
        ReactContext reactContextY = y();
        if (this.d == null && reactContextY != null && uVar.getState().compareAndSet(0, 1)) {
            o(uVar);
        }
    }

    public void t() {
        p1.b.d.d.a.b(y, "ReactInstanceManager.createReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        if (this.r) {
            return;
        }
        this.r = true;
        a0();
    }

    public ViewManager u(String str) {
        ViewManager viewManagerA;
        synchronized (this.l) {
            ReactApplicationContext reactApplicationContext = (ReactApplicationContext) y();
            if (reactApplicationContext != null && reactApplicationContext.hasActiveReactInstance()) {
                synchronized (this.h) {
                    for (o oVar : this.h) {
                        if ((oVar instanceof u) && (viewManagerA = ((u) oVar).a(reactApplicationContext, str)) != null) {
                            return viewManagerA;
                        }
                    }
                    return null;
                }
            }
            return null;
        }
    }

    public void v() {
        UiThreadUtil.assertOnUiThread();
        p1.b.e.b.c.a().c(p1.b.e.c.a.a, "RNCore: Destroy");
        F();
        if (this.s.booleanValue()) {
            p1.b.d.d.a.i("ReactNative", "ReactInstanceManager.destroy called: bail out, already destroying");
            return;
        }
        this.s = Boolean.TRUE;
        if (this.j) {
            this.i.k(false);
            this.i.d();
        }
        H();
        if (this.d != null) {
            this.d = null;
        }
        this.f3030t.b(this.n);
        synchronized (this.l) {
            if (this.m != null) {
                this.m.destroy();
                this.m = null;
            }
        }
        this.r = false;
        this.p = null;
        ResourceDrawableIdHelper.getInstance().clear();
        this.s = Boolean.FALSE;
        synchronized (this.s) {
            this.s.notifyAll();
        }
        synchronized (this.h) {
            this.f = null;
        }
        p1.b.d.d.a.b("ReactNative", "ReactInstanceManager has been destroyed");
    }

    public void w(com.facebook.react.uimanager.u uVar) {
        UiThreadUtil.assertOnUiThread();
        synchronized (this.a) {
            if (this.a.contains(uVar)) {
                ReactContext reactContextY = y();
                this.a.remove(uVar);
                if (reactContextY != null && reactContextY.hasActiveReactInstance()) {
                    x(uVar, reactContextY.getCatalystInstance());
                }
            }
        }
    }

    public ReactContext y() {
        ReactContext reactContext;
        synchronized (this.l) {
            reactContext = this.m;
        }
        return reactContext;
    }

    public com.facebook.react.devsupport.interfaces.d z() {
        return this.i;
    }
}
