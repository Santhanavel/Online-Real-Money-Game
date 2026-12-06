package com.google.firebase.perf.f.b;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesConfigResolverFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Object<com.google.firebase.perf.config.d> {
    private final a a;

    public b(a aVar) {
        this.a = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static com.google.firebase.perf.config.d c(a aVar) {
        com.google.firebase.perf.config.d dVarA = aVar.a();
        dagger.internal.b.c(dVarA, "Cannot return null from a non-@Nullable @Provides method");
        return dVarA;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.perf.config.d get() {
        return c(this.a);
    }
}
