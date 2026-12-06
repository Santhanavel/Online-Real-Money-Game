package io.sentry.android.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
final class MainLooperHandler implements IHandler {
    private final Handler handler;

    MainLooperHandler() {
        this(Looper.getMainLooper());
    }

    @Override // io.sentry.android.core.IHandler
    public Thread getThread() {
        return this.handler.getLooper().getThread();
    }

    @Override // io.sentry.android.core.IHandler
    public void post(Runnable runnable) {
        this.handler.post(runnable);
    }

    MainLooperHandler(Looper looper) {
        this.handler = new Handler(looper);
    }
}
