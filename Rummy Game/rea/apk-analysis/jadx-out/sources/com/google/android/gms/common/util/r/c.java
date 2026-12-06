package com.google.android.gms.common.util.r;

import com.google.android.gms.common.internal.r;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c implements ThreadFactory {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f3621b = new AtomicInteger();
    private final ThreadFactory c = Executors.defaultThreadFactory();

    public c(String str) {
        r.l(str, "Name must not be null");
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.c.newThread(new d(runnable, 0));
        String str = this.a;
        int andIncrement = this.f3621b.getAndIncrement();
        StringBuilder sb = new StringBuilder(str.length() + 13);
        sb.append(str);
        sb.append("[");
        sb.append(andIncrement);
        sb.append("]");
        threadNewThread.setName(sb.toString());
        return threadNewThread;
    }
}
