package com.facebook.imagepipeline.producers;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ThreadHandoffProducerQueueImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class z0 implements y0 {
    private boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque<Runnable> f2957b;
    private final Executor c;

    public z0(Executor executor) {
        p1.b.d.c.k.g(executor);
        this.c = executor;
        this.f2957b = new ArrayDeque();
    }

    @Override // com.facebook.imagepipeline.producers.y0
    public synchronized void a(Runnable runnable) {
        this.f2957b.remove(runnable);
    }

    @Override // com.facebook.imagepipeline.producers.y0
    public synchronized void b(Runnable runnable) {
        if (this.a) {
            this.f2957b.add(runnable);
        } else {
            this.c.execute(runnable);
        }
    }
}
