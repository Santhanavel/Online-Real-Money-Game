package com.facebook.drawee.components;

import android.os.Looper;

/* JADX INFO: compiled from: DeferredReleaser.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static a a;

    /* JADX INFO: renamed from: com.facebook.drawee.components.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeferredReleaser.java */
    public interface InterfaceC0165a {
        void release();
    }

    public static synchronized a b() {
        if (a == null) {
            a = new b();
        }
        return a;
    }

    static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public abstract void a(InterfaceC0165a interfaceC0165a);

    public abstract void d(InterfaceC0165a interfaceC0165a);
}
