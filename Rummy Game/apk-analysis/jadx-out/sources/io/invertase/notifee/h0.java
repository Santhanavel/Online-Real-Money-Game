package io.invertase.notifee;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import app.notifee.core.EventSubscriber;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotifeeReactUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class h0 {
    private static final SparseArray<c> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.facebook.react.w.c f5778b = new a();

    /* JADX INFO: compiled from: NotifeeReactUtils.java */
    static class a implements com.facebook.react.w.c {
        a() {
        }

        @Override // com.facebook.react.w.c
        public void onHeadlessJsTaskFinish(int i) {
            synchronized (h0.a) {
                c cVar = (c) h0.a.get(i);
                if (cVar != null) {
                    h0.a.remove(i);
                    cVar.call();
                }
            }
        }

        @Override // com.facebook.react.w.c
        public void onHeadlessJsTaskStart(int i) {
        }
    }

    /* JADX INFO: compiled from: NotifeeReactUtils.java */
    static class b implements com.facebook.react.k.l {
        final /* synthetic */ com.facebook.react.k a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f5779b;

        b(com.facebook.react.k kVar, c cVar) {
            this.a = kVar;
            this.f5779b = cVar;
        }

        @Override // com.facebook.react.k.l
        public void onReactContextInitialized(ReactContext reactContext) {
            this.a.b0(this);
            Handler handler = new Handler(Looper.getMainLooper());
            final c cVar = this.f5779b;
            cVar.getClass();
            handler.postDelayed(new Runnable() { // from class: io.invertase.notifee.a
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.call();
                }
            }, 100L);
        }
    }

    /* JADX INFO: compiled from: NotifeeReactUtils.java */
    interface c {
        void call();
    }

    static void b() {
        for (int i = 0; i < a.size(); i++) {
            a.valueAt(i).call();
            a.remove(i);
        }
    }

    private static ReactContext c() {
        return ((com.facebook.react.i) EventSubscriber.getContext()).getReactNativeHost().getReactInstanceManager().y();
    }

    static void d() {
        try {
            Object systemService = EventSubscriber.getContext().getSystemService("statusbar");
            Method method = Class.forName("android.app.StatusBarManager").getMethod(Build.VERSION.SDK_INT >= 17 ? "collapsePanels" : "collapse", new Class[0]);
            method.setAccessible(true);
            method.invoke(systemService, new Object[0]);
        } catch (Exception e2) {
            Log.e("HIDE_NOTIF_DRAWER", "", e2);
        }
    }

    private static void e(c cVar) {
        com.facebook.react.k reactInstanceManager = ((com.facebook.react.i) EventSubscriber.getContext()).getReactNativeHost().getReactInstanceManager();
        reactInstanceManager.m(new b(reactInstanceManager, cVar));
        if (reactInstanceManager.C()) {
            return;
        }
        reactInstanceManager.t();
    }

    static boolean f() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Context context = EventSubscriber.getContext();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return false;
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                try {
                    return ((ReactContext) context).getLifecycleState() == LifecycleState.RESUMED;
                } catch (ClassCastException unused) {
                    return true;
                }
            }
        }
        return false;
    }

    static /* synthetic */ void g(com.facebook.react.w.b bVar, c cVar) {
        synchronized (a) {
            if (a.size() == 0) {
                bVar.g(f5778b);
            }
        }
        if (cVar != null) {
            cVar.call();
        }
    }

    static /* synthetic */ void h(String str, WritableMap writableMap, long j, final c cVar) {
        final com.facebook.react.w.b bVarD = com.facebook.react.w.b.d(c());
        com.facebook.react.w.a aVar = new com.facebook.react.w.a(str, writableMap, j, true);
        synchronized (a) {
            if (a.size() == 0) {
                bVarD.b(f5778b);
            }
        }
        a.put(bVarD.k(aVar), new c() { // from class: io.invertase.notifee.f0
            @Override // io.invertase.notifee.h0.c
            public final void call() {
                h0.g(bVarD, cVar);
            }
        });
    }

    static void i(Promise promise, Exception exc, Boolean bool) {
        if (exc != null) {
            promise.reject(exc);
        } else {
            promise.resolve(bool);
        }
    }

    static void j(Promise promise, Exception exc) {
        if (exc != null) {
            promise.reject(exc);
        } else {
            promise.resolve(null);
        }
    }

    static void k(Promise promise, Exception exc, Bundle bundle) {
        if (exc != null) {
            promise.reject(exc);
        } else if (bundle != null) {
            promise.resolve(Arguments.fromBundle(bundle));
        } else {
            promise.resolve(null);
        }
    }

    static void l(Promise promise, Exception exc, List<Bundle> list) {
        if (exc != null) {
            promise.reject(exc);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(Arguments.fromBundle(it.next()));
        }
        promise.resolve(writableArrayCreateArray);
    }

    static void m(Promise promise, Exception exc, List<String> list) {
        if (exc != null) {
            promise.reject(exc);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(it.next());
        }
        promise.resolve(writableArrayCreateArray);
    }

    static void n(String str, WritableMap writableMap) {
        try {
            ReactContext reactContextC = c();
            if (reactContextC != null && reactContextC.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContextC.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
            }
        } catch (Exception e2) {
            Log.e("SEND_EVENT", "", e2);
        }
    }

    static void o(final String str, final WritableMap writableMap, final long j, final c cVar) {
        c cVar2 = new c() { // from class: io.invertase.notifee.e0
            @Override // io.invertase.notifee.h0.c
            public final void call() {
                h0.h(str, writableMap, j, cVar);
            }
        };
        if (c() == null) {
            e(cVar2);
        } else {
            cVar2.call();
        }
    }
}
