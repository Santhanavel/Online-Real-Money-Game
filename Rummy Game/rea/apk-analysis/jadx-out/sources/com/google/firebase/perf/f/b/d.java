package com.google.firebase.perf.f.b;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesFirebaseInstallationsFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Object<com.google.firebase.installations.h> {
    private final a a;

    public d(a aVar) {
        this.a = aVar;
    }

    public static d a(a aVar) {
        return new d(aVar);
    }

    public static com.google.firebase.installations.h c(a aVar) {
        com.google.firebase.installations.h hVarC = aVar.c();
        dagger.internal.b.c(hVarC, "Cannot return null from a non-@Nullable @Provides method");
        return hVarC;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.installations.h get() {
        return c(this.a);
    }
}
