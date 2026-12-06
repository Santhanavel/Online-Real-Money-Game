package com.google.android.gms.tasks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class k implements l {
    private final CountDownLatch a = new CountDownLatch(1);

    /* synthetic */ k(j jVar) {
    }

    public final void a() throws InterruptedException {
        this.a.await();
    }

    @Override // com.google.android.gms.tasks.b
    public final void b() {
        this.a.countDown();
    }

    public final boolean c(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.a.await(j, timeUnit);
    }

    @Override // com.google.android.gms.tasks.c
    public final void onFailure(Exception exc) {
        this.a.countDown();
    }

    @Override // com.google.android.gms.tasks.d
    public final void onSuccess(Object obj) {
        this.a.countDown();
    }
}
