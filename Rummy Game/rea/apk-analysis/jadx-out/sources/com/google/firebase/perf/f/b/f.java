package com.google.firebase.perf.f.b;

import com.google.firebase.perf.config.RemoteConfigManager;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesRemoteConfigManagerFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements Object<RemoteConfigManager> {
    private final a a;

    public f(a aVar) {
        this.a = aVar;
    }

    public static f a(a aVar) {
        return new f(aVar);
    }

    public static RemoteConfigManager c(a aVar) {
        RemoteConfigManager remoteConfigManagerE = aVar.e();
        dagger.internal.b.c(remoteConfigManagerE, "Cannot return null from a non-@Nullable @Provides method");
        return remoteConfigManagerE;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager get() {
        return c(this.a);
    }
}
