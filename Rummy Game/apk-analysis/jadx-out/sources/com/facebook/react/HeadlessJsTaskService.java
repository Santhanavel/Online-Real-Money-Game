package com.facebook.react;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HeadlessJsTaskService extends Service implements com.facebook.react.w.c {
    private static PowerManager.WakeLock sWakeLock;
    private final Set<Integer> mActiveTasks = new CopyOnWriteArraySet();

    class a implements k.l {
        final /* synthetic */ com.facebook.react.w.a a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f2966b;

        a(com.facebook.react.w.a aVar, k kVar) {
            this.a = aVar;
            this.f2966b = kVar;
        }

        @Override // com.facebook.react.k.l
        public void onReactContextInitialized(ReactContext reactContext) {
            HeadlessJsTaskService.this.invokeStartTask(reactContext, this.a);
            this.f2966b.b0(this);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.facebook.react.w.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.facebook.react.w.a f2967b;

        b(com.facebook.react.w.b bVar, com.facebook.react.w.a aVar) {
            this.a = bVar;
            this.f2967b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            HeadlessJsTaskService.this.mActiveTasks.add(Integer.valueOf(this.a.k(this.f2967b)));
        }
    }

    @SuppressLint({"WakelockTimeout"})
    public static void acquireWakeLockNow(Context context) {
        PowerManager.WakeLock wakeLock = sWakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            com.facebook.infer.annotation.a.c(powerManager);
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, HeadlessJsTaskService.class.getCanonicalName());
            sWakeLock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            sWakeLock.acquire();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeStartTask(ReactContext reactContext, com.facebook.react.w.a aVar) {
        com.facebook.react.w.b bVarD = com.facebook.react.w.b.d(reactContext);
        bVarD.b(this);
        UiThreadUtil.runOnUiThread(new b(bVarD, aVar));
    }

    protected n getReactNativeHost() {
        return ((i) getApplication()).getReactNativeHost();
    }

    protected com.facebook.react.w.a getTaskConfig(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        ReactContext reactContextY;
        super.onDestroy();
        if (getReactNativeHost().hasInstance() && (reactContextY = getReactNativeHost().getReactInstanceManager().y()) != null) {
            com.facebook.react.w.b.d(reactContextY).g(this);
        }
        PowerManager.WakeLock wakeLock = sWakeLock;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    @Override // com.facebook.react.w.c
    public void onHeadlessJsTaskFinish(int i) {
        this.mActiveTasks.remove(Integer.valueOf(i));
        if (this.mActiveTasks.size() == 0) {
            stopSelf();
        }
    }

    @Override // com.facebook.react.w.c
    public void onHeadlessJsTaskStart(int i) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        com.facebook.react.w.a taskConfig = getTaskConfig(intent);
        if (taskConfig == null) {
            return 2;
        }
        startTask(taskConfig);
        return 3;
    }

    protected void startTask(com.facebook.react.w.a aVar) {
        UiThreadUtil.assertOnUiThread();
        acquireWakeLockNow(this);
        k reactInstanceManager = getReactNativeHost().getReactInstanceManager();
        ReactContext reactContextY = reactInstanceManager.y();
        if (reactContextY != null) {
            invokeStartTask(reactContextY, aVar);
        } else {
            reactInstanceManager.m(new a(aVar, reactInstanceManager));
            reactInstanceManager.t();
        }
    }
}
