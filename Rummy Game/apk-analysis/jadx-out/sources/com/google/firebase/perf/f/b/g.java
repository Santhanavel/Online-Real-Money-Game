package com.google.firebase.perf.f.b;

import com.google.firebase.perf.session.SessionManager;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesSessionManagerFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Object<SessionManager> {
    private final a a;

    public g(a aVar) {
        this.a = aVar;
    }

    public static g a(a aVar) {
        return new g(aVar);
    }

    public static SessionManager c(a aVar) {
        SessionManager sessionManagerF = aVar.f();
        dagger.internal.b.c(sessionManagerF, "Cannot return null from a non-@Nullable @Provides method");
        return sessionManagerF;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionManager get() {
        return c(this.a);
    }
}
