package com.google.firebase.perf.f.b;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesFirebaseAppFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Object<com.google.firebase.h> {
    private final a a;

    public c(a aVar) {
        this.a = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static com.google.firebase.h c(a aVar) {
        com.google.firebase.h hVarB = aVar.b();
        dagger.internal.b.c(hVarB, "Cannot return null from a non-@Nullable @Provides method");
        return hVarB;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.h get() {
        return c(this.a);
    }
}
