package com.facebook.drawee.backends.pipeline;

import android.content.res.Resources;
import com.facebook.imagepipeline.cache.s;
import java.util.concurrent.Executor;
import p1.b.d.c.n;

/* JADX INFO: compiled from: PipelineDraweeControllerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    private Resources a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.facebook.drawee.components.a f2707b;
    private com.facebook.imagepipeline.f.a c;
    private Executor d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> f2708e;
    private p1.b.d.c.f<com.facebook.imagepipeline.f.a> f;
    private n<Boolean> g;

    public void a(Resources resources, com.facebook.drawee.components.a aVar, com.facebook.imagepipeline.f.a aVar2, Executor executor, s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, p1.b.d.c.f<com.facebook.imagepipeline.f.a> fVar, n<Boolean> nVar) {
        this.a = resources;
        this.f2707b = aVar;
        this.c = aVar2;
        this.d = executor;
        this.f2708e = sVar;
        this.f = fVar;
        this.g = nVar;
    }

    protected d b(Resources resources, com.facebook.drawee.components.a aVar, com.facebook.imagepipeline.f.a aVar2, Executor executor, s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, p1.b.d.c.f<com.facebook.imagepipeline.f.a> fVar) {
        return new d(resources, aVar, aVar2, executor, sVar, fVar);
    }

    public d c() {
        d dVarB = b(this.a, this.f2707b, this.c, this.d, this.f2708e, this.f);
        n<Boolean> nVar = this.g;
        if (nVar != null) {
            dVarB.A0(nVar.get().booleanValue());
        }
        return dVarB;
    }
}
