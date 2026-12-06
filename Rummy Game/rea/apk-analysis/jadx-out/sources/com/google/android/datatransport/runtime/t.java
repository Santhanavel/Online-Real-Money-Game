package com.google.android.datatransport.runtime;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: classes2.dex */
public class t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile u f3372e;
    private final com.google.android.datatransport.runtime.a0.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.a0.a f3373b;
    private final com.google.android.datatransport.runtime.z.e c;
    private final com.google.android.datatransport.runtime.scheduling.jobscheduling.t d;

    t(com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2, com.google.android.datatransport.runtime.z.e eVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.t tVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.v vVar) {
        this.a = aVar;
        this.f3373b = aVar2;
        this.c = eVar;
        this.d = tVar;
        vVar.a();
    }

    private j b(o oVar) {
        j.a aVarA = j.a();
        aVarA.i(this.a.a());
        aVarA.k(this.f3373b.a());
        aVarA.j(oVar.g());
        aVarA.h(new i(oVar.b(), oVar.d()));
        aVarA.g(oVar.c().a());
        return aVarA.d();
    }

    public static t c() {
        u uVar = f3372e;
        if (uVar != null) {
            return uVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<com.google.android.datatransport.b> d(g gVar) {
        return gVar instanceof h ? Collections.unmodifiableSet(((h) gVar).a()) : Collections.singleton(com.google.android.datatransport.b.b("proto"));
    }

    public static void f(Context context) {
        if (f3372e == null) {
            synchronized (t.class) {
                if (f3372e == null) {
                    u.a aVarC = f.c();
                    aVarC.a(context);
                    f3372e = aVarC.F();
                }
            }
        }
    }

    @Override // com.google.android.datatransport.runtime.s
    public void a(o oVar, com.google.android.datatransport.g gVar) {
        this.c.a(oVar.f().f(oVar.c().c()), b(oVar), gVar);
    }

    public com.google.android.datatransport.runtime.scheduling.jobscheduling.t e() {
        return this.d;
    }

    public com.google.android.datatransport.f g(g gVar) {
        Set<com.google.android.datatransport.b> setD = d(gVar);
        p.a aVarA = p.a();
        aVarA.b(gVar.getName());
        aVarA.c(gVar.getExtras());
        return new q(setD, aVarA.a(), this);
    }
}
