package com.clevertap.android.sdk.task;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: MainLooperHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends Handler {
    private Runnable a;

    public e() {
        super(Looper.getMainLooper());
        this.a = null;
    }

    public Runnable a() {
        return this.a;
    }

    public void b(Runnable runnable) {
        this.a = runnable;
    }
}
