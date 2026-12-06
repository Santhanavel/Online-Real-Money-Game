package com.google.firebase.perf.f.b;

import com.google.firebase.remoteconfig.s;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Object<com.google.firebase.m.b<s>> {
    private final a a;

    public e(a aVar) {
        this.a = aVar;
    }

    public static e a(a aVar) {
        return new e(aVar);
    }

    public static com.google.firebase.m.b<s> c(a aVar) {
        com.google.firebase.m.b<s> bVarD = aVar.d();
        dagger.internal.b.c(bVarD, "Cannot return null from a non-@Nullable @Provides method");
        return bVarD;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.m.b<s> get() {
        return c(this.a);
    }
}
