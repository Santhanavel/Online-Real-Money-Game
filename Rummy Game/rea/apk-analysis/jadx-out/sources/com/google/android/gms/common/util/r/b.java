package com.google.android.gms.common.util.r;

import com.google.android.gms.common.internal.r;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b implements ThreadFactory {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f3620b = Executors.defaultThreadFactory();

    public b(String str) {
        r.l(str, "Name must not be null");
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f3620b.newThread(new d(runnable, 0));
        threadNewThread.setName(this.a);
        return threadNewThread;
    }
}
