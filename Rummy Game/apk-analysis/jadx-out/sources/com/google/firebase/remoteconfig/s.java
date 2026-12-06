package com.google.firebase.remoteconfig;

import android.content.Context;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: RemoteConfigComponent.java */
/* JADX INFO: loaded from: classes2.dex */
public class s {
    private static final com.google.android.gms.common.util.f j = com.google.android.gms.common.util.i.d();
    private static final Random k = new Random();
    private final Map<String, o> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4908b;
    private final ExecutorService c;
    private final com.google.firebase.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.installations.h f4909e;
    private final com.google.firebase.abt.b f;
    private final com.google.firebase.m.b<com.google.firebase.analytics.a.a> g;
    private final String h;
    private Map<String, String> i;

    s(Context context, com.google.firebase.h hVar, com.google.firebase.installations.h hVar2, com.google.firebase.abt.b bVar, com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar2) {
        this(context, Executors.newCachedThreadPool(), hVar, hVar2, bVar, bVar2, true);
    }

    private com.google.firebase.remoteconfig.internal.j c(String str, String str2) {
        return com.google.firebase.remoteconfig.internal.j.f(Executors.newCachedThreadPool(), com.google.firebase.remoteconfig.internal.o.c(this.f4908b, String.format("%s_%s_%s_%s.json", "frc", this.h, str, str2)));
    }

    private com.google.firebase.remoteconfig.internal.m g(com.google.firebase.remoteconfig.internal.j jVar, com.google.firebase.remoteconfig.internal.j jVar2) {
        return new com.google.firebase.remoteconfig.internal.m(this.c, jVar, jVar2);
    }

    static com.google.firebase.remoteconfig.internal.n h(Context context, String str, String str2) {
        return new com.google.firebase.remoteconfig.internal.n(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    private static com.google.firebase.remoteconfig.internal.s i(com.google.firebase.h hVar, String str, com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar) {
        if (k(hVar) && str.equals("firebase")) {
            return new com.google.firebase.remoteconfig.internal.s(bVar);
        }
        return null;
    }

    private static boolean j(com.google.firebase.h hVar, String str) {
        return str.equals("firebase") && k(hVar);
    }

    private static boolean k(com.google.firebase.h hVar) {
        return hVar.n().equals("[DEFAULT]");
    }

    static /* synthetic */ com.google.firebase.analytics.a.a l() {
        return null;
    }

    synchronized o a(com.google.firebase.h hVar, String str, com.google.firebase.installations.h hVar2, com.google.firebase.abt.b bVar, Executor executor, com.google.firebase.remoteconfig.internal.j jVar, com.google.firebase.remoteconfig.internal.j jVar2, com.google.firebase.remoteconfig.internal.j jVar3, com.google.firebase.remoteconfig.internal.l lVar, com.google.firebase.remoteconfig.internal.m mVar, com.google.firebase.remoteconfig.internal.n nVar) {
        if (!this.a.containsKey(str)) {
            o oVar = new o(this.f4908b, hVar, hVar2, j(hVar, str) ? bVar : null, executor, jVar, jVar2, jVar3, lVar, mVar, nVar);
            oVar.y();
            this.a.put(str, oVar);
        }
        return this.a.get(str);
    }

    public synchronized o b(String str) {
        com.google.firebase.remoteconfig.internal.j jVarC;
        com.google.firebase.remoteconfig.internal.j jVarC2;
        com.google.firebase.remoteconfig.internal.j jVarC3;
        com.google.firebase.remoteconfig.internal.n nVarH;
        com.google.firebase.remoteconfig.internal.m mVarG;
        jVarC = c(str, "fetch");
        jVarC2 = c(str, "activate");
        jVarC3 = c(str, "defaults");
        nVarH = h(this.f4908b, this.h, str);
        mVarG = g(jVarC2, jVarC3);
        final com.google.firebase.remoteconfig.internal.s sVarI = i(this.d, str, this.g);
        if (sVarI != null) {
            Objects.requireNonNull(sVarI);
            mVarG.a(new com.google.android.gms.common.util.d() { // from class: com.google.firebase.remoteconfig.m
                @Override // com.google.android.gms.common.util.d
                public final void a(Object obj, Object obj2) {
                    sVarI.a((String) obj, (com.google.firebase.remoteconfig.internal.k) obj2);
                }
            });
        }
        return a(this.d, str, this.f4909e, this.f, this.c, jVarC, jVarC2, jVarC3, e(str, jVarC, nVarH), mVarG, nVarH);
    }

    o d() {
        return b("firebase");
    }

    synchronized com.google.firebase.remoteconfig.internal.l e(String str, com.google.firebase.remoteconfig.internal.j jVar, com.google.firebase.remoteconfig.internal.n nVar) {
        return new com.google.firebase.remoteconfig.internal.l(this.f4909e, k(this.d) ? this.g : new com.google.firebase.m.b() { // from class: com.google.firebase.remoteconfig.k
            @Override // com.google.firebase.m.b
            public final Object get() {
                return s.l();
            }
        }, this.c, j, k, jVar, f(this.d.o().b(), str, nVar), nVar, this.i);
    }

    ConfigFetchHttpClient f(String str, String str2, com.google.firebase.remoteconfig.internal.n nVar) {
        return new ConfigFetchHttpClient(this.f4908b, this.d.o().c(), str, str2, nVar.c(), nVar.c());
    }

    protected s(Context context, ExecutorService executorService, com.google.firebase.h hVar, com.google.firebase.installations.h hVar2, com.google.firebase.abt.b bVar, com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar2, boolean z) {
        this.a = new HashMap();
        this.i = new HashMap();
        this.f4908b = context;
        this.c = executorService;
        this.d = hVar;
        this.f4909e = hVar2;
        this.f = bVar;
        this.g = bVar2;
        this.h = hVar.o().c();
        if (z) {
            com.google.android.gms.tasks.h.d(executorService, new Callable() { // from class: com.google.firebase.remoteconfig.n
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.d();
                }
            });
        }
    }
}
