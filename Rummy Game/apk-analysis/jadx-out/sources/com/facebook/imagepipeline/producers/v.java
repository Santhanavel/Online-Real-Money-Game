package com.facebook.imagepipeline.producers;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExperimentalThreadHandoffProducerQueueImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class v implements y0 {
    private final Executor a;

    public v(Executor executor) {
        p1.b.d.c.k.g(executor);
        this.a = executor;
    }

    @Override // com.facebook.imagepipeline.producers.y0
    public void a(Runnable runnable) {
    }

    @Override // com.facebook.imagepipeline.producers.y0
    public void b(Runnable runnable) {
        this.a.execute(runnable);
    }
}
