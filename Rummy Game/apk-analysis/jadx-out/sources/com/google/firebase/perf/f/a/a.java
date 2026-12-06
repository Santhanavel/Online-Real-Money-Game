package com.google.firebase.perf.f.a;

import com.google.android.datatransport.f;
import com.google.firebase.h;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.config.d;
import com.google.firebase.perf.f.b.c;
import com.google.firebase.perf.f.b.e;
import com.google.firebase.perf.f.b.g;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.remoteconfig.s;
import javax.inject.Provider;

/* JADX INFO: compiled from: DaggerFirebasePerformanceComponent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.google.firebase.perf.f.a.b {
    private Provider<h> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Provider<com.google.firebase.m.b<s>> f4824b;
    private Provider<com.google.firebase.installations.h> c;
    private Provider<com.google.firebase.m.b<f>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Provider<RemoteConfigManager> f4825e;
    private Provider<d> f;
    private Provider<SessionManager> g;
    private Provider<com.google.firebase.perf.b> h;

    /* JADX INFO: compiled from: DaggerFirebasePerformanceComponent.java */
    public static final class b {
        private com.google.firebase.perf.f.b.a a;

        public com.google.firebase.perf.f.a.b a() {
            dagger.internal.b.a(this.a, com.google.firebase.perf.f.b.a.class);
            return new a(this.a);
        }

        public b b(com.google.firebase.perf.f.b.a aVar) {
            dagger.internal.b.b(aVar);
            this.a = aVar;
            return this;
        }

        private b() {
        }
    }

    public static b b() {
        return new b();
    }

    private void c(com.google.firebase.perf.f.b.a aVar) {
        this.a = c.a(aVar);
        this.f4824b = e.a(aVar);
        this.c = com.google.firebase.perf.f.b.d.a(aVar);
        this.d = com.google.firebase.perf.f.b.h.a(aVar);
        this.f4825e = com.google.firebase.perf.f.b.f.a(aVar);
        this.f = com.google.firebase.perf.f.b.b.a(aVar);
        g gVarA = g.a(aVar);
        this.g = gVarA;
        this.h = dagger.internal.a.a(com.google.firebase.perf.d.a(this.a, this.f4824b, this.c, this.d, this.f4825e, this.f, gVarA));
    }

    @Override // com.google.firebase.perf.f.a.b
    public com.google.firebase.perf.b a() {
        return this.h.get();
    }

    private a(com.google.firebase.perf.f.b.a aVar) {
        c(aVar);
    }
}
