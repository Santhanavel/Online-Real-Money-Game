package com.google.firebase.perf;

import com.google.android.datatransport.f;
import com.google.firebase.h;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.remoteconfig.s;
import javax.inject.Provider;

/* JADX INFO: compiled from: FirebasePerformance_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Object<b> {
    private final Provider<h> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<com.google.firebase.m.b<s>> f4816b;
    private final Provider<com.google.firebase.installations.h> c;
    private final Provider<com.google.firebase.m.b<f>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<RemoteConfigManager> f4817e;
    private final Provider<com.google.firebase.perf.config.d> f;
    private final Provider<SessionManager> g;

    public d(Provider<h> provider, Provider<com.google.firebase.m.b<s>> provider2, Provider<com.google.firebase.installations.h> provider3, Provider<com.google.firebase.m.b<f>> provider4, Provider<RemoteConfigManager> provider5, Provider<com.google.firebase.perf.config.d> provider6, Provider<SessionManager> provider7) {
        this.a = provider;
        this.f4816b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.f4817e = provider5;
        this.f = provider6;
        this.g = provider7;
    }

    public static d a(Provider<h> provider, Provider<com.google.firebase.m.b<s>> provider2, Provider<com.google.firebase.installations.h> provider3, Provider<com.google.firebase.m.b<f>> provider4, Provider<RemoteConfigManager> provider5, Provider<com.google.firebase.perf.config.d> provider6, Provider<SessionManager> provider7) {
        return new d(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static b c(h hVar, com.google.firebase.m.b<s> bVar, com.google.firebase.installations.h hVar2, com.google.firebase.m.b<f> bVar2, RemoteConfigManager remoteConfigManager, com.google.firebase.perf.config.d dVar, SessionManager sessionManager) {
        return new b(hVar, bVar, hVar2, bVar2, remoteConfigManager, dVar, sessionManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.a.get(), this.f4816b.get(), this.c.get(), this.d.get(), this.f4817e.get(), this.f.get(), this.g.get());
    }
}
