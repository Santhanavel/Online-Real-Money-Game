package com.facebook.imagepipeline.c;

import android.os.Process;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: PriorityThreadFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements ThreadFactory {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2801b;
    private final boolean c;
    private final AtomicInteger d = new AtomicInteger(1);

    /* JADX INFO: compiled from: PriorityThreadFactory.java */
    class a implements Runnable {
        final /* synthetic */ Runnable a;

        a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Process.setThreadPriority(n.this.a);
            } catch (Throwable unused) {
            }
            this.a.run();
        }
    }

    public n(int i, String str, boolean z) {
        this.a = i;
        this.f2801b = str;
        this.c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str;
        a aVar = new a(runnable);
        if (this.c) {
            str = this.f2801b + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.d.getAndIncrement();
        } else {
            str = this.f2801b;
        }
        return new Thread(aVar, str);
    }
}
