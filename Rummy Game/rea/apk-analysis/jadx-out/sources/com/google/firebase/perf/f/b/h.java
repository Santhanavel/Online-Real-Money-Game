package com.google.firebase.perf.f.b;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesTransportFactoryProviderFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Object<com.google.firebase.m.b<com.google.android.datatransport.f>> {
    private final a a;

    public h(a aVar) {
        this.a = aVar;
    }

    public static h a(a aVar) {
        return new h(aVar);
    }

    public static com.google.firebase.m.b<com.google.android.datatransport.f> c(a aVar) {
        com.google.firebase.m.b<com.google.android.datatransport.f> bVarG = aVar.g();
        dagger.internal.b.c(bVarG, "Cannot return null from a non-@Nullable @Provides method");
        return bVarG;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.m.b<com.google.android.datatransport.f> get() {
        return c(this.a);
    }
}
