package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.w;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.x;
import com.google.android.datatransport.runtime.z.j.j0;
import com.google.android.datatransport.runtime.z.j.m0;
import com.google.android.datatransport.runtime.z.j.n0;
import com.google.android.datatransport.runtime.z.j.o0;
import com.google.android.datatransport.runtime.z.j.p0;
import com.google.android.datatransport.runtime.z.j.r0;
import com.google.android.datatransport.runtime.z.j.s0;
import com.google.android.datatransport.runtime.z.j.u0;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes2.dex */
final class f extends u {
    private Provider<Executor> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Provider<Context> f3334b;
    private Provider c;
    private Provider d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Provider f3335e;
    private Provider<String> f;
    private Provider<r0> g;
    private Provider<SchedulerConfig> h;
    private Provider<x> i;
    private Provider<com.google.android.datatransport.runtime.z.c> j;
    private Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.t> k;
    private Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.v> l;
    private Provider<t> m;

    /* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
    private static final class b implements u.a {
        private Context a;

        private b() {
        }

        @Override // com.google.android.datatransport.runtime.u.a
        public u F() {
            com.google.android.datatransport.runtime.dagger.internal.d.a(this.a, Context.class);
            return new f(this.a);
        }

        @Override // com.google.android.datatransport.runtime.u.a
        public /* bridge */ /* synthetic */ u.a a(Context context) {
            b(context);
            return this;
        }

        public b b(Context context) {
            com.google.android.datatransport.runtime.dagger.internal.d.b(context);
            this.a = context;
            return this;
        }
    }

    public static u.a c() {
        return new b();
    }

    private void f(Context context) {
        this.a = com.google.android.datatransport.runtime.dagger.internal.a.b(l.a());
        com.google.android.datatransport.runtime.dagger.internal.b bVarA = com.google.android.datatransport.runtime.dagger.internal.c.a(context);
        this.f3334b = bVarA;
        com.google.android.datatransport.runtime.backends.i iVarA = com.google.android.datatransport.runtime.backends.i.a(bVarA, com.google.android.datatransport.runtime.a0.c.a(), com.google.android.datatransport.runtime.a0.d.a());
        this.c = iVarA;
        this.d = com.google.android.datatransport.runtime.dagger.internal.a.b(com.google.android.datatransport.runtime.backends.k.a(this.f3334b, iVarA));
        this.f3335e = u0.a(this.f3334b, m0.a(), o0.a());
        this.f = n0.a(this.f3334b);
        this.g = com.google.android.datatransport.runtime.dagger.internal.a.b(s0.a(com.google.android.datatransport.runtime.a0.c.a(), com.google.android.datatransport.runtime.a0.d.a(), p0.a(), this.f3335e, this.f));
        com.google.android.datatransport.runtime.z.g gVarB = com.google.android.datatransport.runtime.z.g.b(com.google.android.datatransport.runtime.a0.c.a());
        this.h = gVarB;
        com.google.android.datatransport.runtime.z.i iVarA2 = com.google.android.datatransport.runtime.z.i.a(this.f3334b, this.g, gVarB, com.google.android.datatransport.runtime.a0.d.a());
        this.i = iVarA2;
        Provider<Executor> provider = this.a;
        Provider provider2 = this.d;
        Provider<r0> provider3 = this.g;
        this.j = com.google.android.datatransport.runtime.z.d.a(provider, provider2, iVarA2, provider3, provider3);
        Provider<Context> provider4 = this.f3334b;
        Provider provider5 = this.d;
        Provider<r0> provider6 = this.g;
        this.k = com.google.android.datatransport.runtime.scheduling.jobscheduling.u.a(provider4, provider5, provider6, this.i, this.a, provider6, com.google.android.datatransport.runtime.a0.c.a(), com.google.android.datatransport.runtime.a0.d.a(), this.g);
        Provider<Executor> provider7 = this.a;
        Provider<r0> provider8 = this.g;
        this.l = w.a(provider7, provider8, this.i, provider8);
        this.m = com.google.android.datatransport.runtime.dagger.internal.a.b(v.a(com.google.android.datatransport.runtime.a0.c.a(), com.google.android.datatransport.runtime.a0.d.a(), this.j, this.k, this.l));
    }

    @Override // com.google.android.datatransport.runtime.u
    j0 a() {
        return this.g.get();
    }

    @Override // com.google.android.datatransport.runtime.u
    t b() {
        return this.m.get();
    }

    private f(Context context) {
        f(context);
    }
}
