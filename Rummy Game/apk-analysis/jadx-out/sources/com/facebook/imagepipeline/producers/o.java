package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.ImageRequest;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DelayProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    private final n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f2930b;

    /* JADX INFO: compiled from: DelayProducer.java */
    class a implements Runnable {
        final /* synthetic */ l a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f2931b;

        a(l lVar, o0 o0Var) {
            this.a = lVar;
            this.f2931b = o0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.a.b(this.a, this.f2931b);
        }
    }

    public o(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var, ScheduledExecutorService scheduledExecutorService) {
        this.a = n0Var;
        this.f2930b = scheduledExecutorService;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var) {
        ImageRequest imageRequestE = o0Var.e();
        ScheduledExecutorService scheduledExecutorService = this.f2930b;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.schedule(new a(lVar, o0Var), imageRequestE.d(), TimeUnit.MILLISECONDS);
        } else {
            this.a.b(lVar, o0Var);
        }
    }
}
