package com.facebook.imagepipeline.c;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: DefaultExecutorSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2777b;
    private final Executor c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f2778e;
    private final Executor a = Executors.newFixedThreadPool(2, new n(10, "FrescoIoBoundExecutor", true));
    private final Executor d = Executors.newFixedThreadPool(1, new n(10, "FrescoLightWeightBackgroundExecutor", true));

    public b(int i) {
        this.f2777b = Executors.newFixedThreadPool(i, new n(10, "FrescoDecodeExecutor", true));
        this.c = Executors.newFixedThreadPool(i, new n(10, "FrescoBackgroundExecutor", true));
        this.f2778e = Executors.newScheduledThreadPool(i, new n(10, "FrescoBackgroundExecutor", true));
    }

    @Override // com.facebook.imagepipeline.c.f
    public Executor a() {
        return this.f2777b;
    }

    @Override // com.facebook.imagepipeline.c.f
    public Executor b() {
        return this.d;
    }

    @Override // com.facebook.imagepipeline.c.f
    public Executor c() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.c.f
    public Executor d() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.c.f
    public Executor e() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.c.f
    public Executor f() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.c.f
    public ScheduledExecutorService g() {
        return this.f2778e;
    }
}
