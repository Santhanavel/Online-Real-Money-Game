package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    private static int a = 4225;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f3580b = new Object();
    private static w1 c = null;
    static HandlerThread d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f3581e = false;

    public static int a() {
        return a;
    }

    public static i b(Context context) {
        synchronized (f3580b) {
            if (c == null) {
                c = new w1(context.getApplicationContext(), f3581e ? c().getLooper() : context.getMainLooper());
            }
        }
        return c;
    }

    public static HandlerThread c() {
        synchronized (f3580b) {
            HandlerThread handlerThread = d;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            d = handlerThread2;
            handlerThread2.start();
            return d;
        }
    }

    protected abstract void d(s1 s1Var, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        d(new s1(str, str2, i, z), serviceConnection, str3);
    }

    protected abstract boolean f(s1 s1Var, ServiceConnection serviceConnection, String str, Executor executor);
}
