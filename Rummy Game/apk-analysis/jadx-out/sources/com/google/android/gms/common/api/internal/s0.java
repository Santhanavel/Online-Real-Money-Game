package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 implements y0 {
    private final b1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f3522b;
    private final Context c;
    private final com.google.android.gms.common.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.gms.common.b f3523e;
    private int f;
    private int h;
    private p1.c.a.c.e.g k;
    private boolean l;
    private boolean m;
    private boolean n;
    private com.google.android.gms.common.internal.k o;
    private boolean p;
    private boolean q;
    private final com.google.android.gms.common.internal.e r;
    private final Map<com.google.android.gms.common.api.a<?>, Boolean> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> f3524t;
    private int g = 0;
    private final Bundle i = new Bundle();
    private final Set<com.google.android.gms.common.api.a.c> j = new HashSet();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayList<Future<?>> f3525u = new ArrayList<>();

    public s0(b1 b1Var, com.google.android.gms.common.internal.e eVar, Map<com.google.android.gms.common.api.a<?>, Boolean> map, com.google.android.gms.common.f fVar, com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> abstractC0221a, Lock lock, Context context) {
        this.a = b1Var;
        this.r = eVar;
        this.s = map;
        this.d = fVar;
        this.f3524t = abstractC0221a;
        this.f3522b = lock;
        this.c = context;
    }

    static /* bridge */ /* synthetic */ void B(s0 s0Var, p1.c.a.c.e.b.l lVar) {
        if (s0Var.o(0)) {
            com.google.android.gms.common.b bVarG = lVar.G();
            if (!bVarG.a0()) {
                if (!s0Var.q(bVarG)) {
                    s0Var.l(bVarG);
                    return;
                } else {
                    s0Var.i();
                    s0Var.n();
                    return;
                }
            }
            com.google.android.gms.common.internal.x0 x0VarH = lVar.H();
            com.google.android.gms.common.internal.r.k(x0VarH);
            com.google.android.gms.common.internal.x0 x0Var = x0VarH;
            com.google.android.gms.common.b bVarG2 = x0Var.G();
            if (!bVarG2.a0()) {
                String strValueOf = String.valueOf(bVarG2);
                String.valueOf(strValueOf).length();
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(strValueOf)), new Exception());
                s0Var.l(bVarG2);
                return;
            }
            s0Var.n = true;
            com.google.android.gms.common.internal.k kVarH = x0Var.H();
            com.google.android.gms.common.internal.r.k(kVarH);
            s0Var.o = kVarH;
            s0Var.p = x0Var.L();
            s0Var.q = x0Var.T();
            s0Var.n();
        }
    }

    private final void J() {
        ArrayList<Future<?>> arrayList = this.f3525u;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).cancel(true);
        }
        this.f3525u.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        this.m = false;
        this.a.n.p = Collections.emptySet();
        for (com.google.android.gms.common.api.a.c<?> cVar : this.j) {
            if (!this.a.g.containsKey(cVar)) {
                this.a.g.put(cVar, new com.google.android.gms.common.b(17, null));
            }
        }
    }

    private final void j(boolean z) {
        p1.c.a.c.e.g gVar = this.k;
        if (gVar != null) {
            if (gVar.isConnected() && z) {
                gVar.p();
            }
            gVar.b();
            com.google.android.gms.common.internal.r.k(this.r);
            this.o = null;
        }
    }

    private final void k() {
        this.a.n();
        c1.a().execute(new g0(this));
        p1.c.a.c.e.g gVar = this.k;
        if (gVar != null) {
            if (this.p) {
                com.google.android.gms.common.internal.k kVar = this.o;
                com.google.android.gms.common.internal.r.k(kVar);
                gVar.o(kVar, this.q);
            }
            j(false);
        }
        Iterator<com.google.android.gms.common.api.a.c<?>> it = this.a.g.keySet().iterator();
        while (it.hasNext()) {
            com.google.android.gms.common.api.a.f fVar = this.a.f.get(it.next());
            com.google.android.gms.common.internal.r.k(fVar);
            fVar.b();
        }
        this.a.o.a(this.i.isEmpty() ? null : this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(com.google.android.gms.common.b bVar) {
        J();
        j(!bVar.T());
        this.a.p(bVar);
        this.a.o.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(com.google.android.gms.common.b bVar, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        int iB = aVar.c().b();
        if ((!z || bVar.T() || this.d.c(bVar.G()) != null) && (this.f3523e == null || iB < this.f)) {
            this.f3523e = bVar;
            this.f = iB;
        }
        this.a.g.put(aVar.b(), bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        if (this.h != 0) {
            return;
        }
        if (!this.m || this.n) {
            ArrayList arrayList = new ArrayList();
            this.g = 1;
            this.h = this.a.f.size();
            for (com.google.android.gms.common.api.a.c<?> cVar : this.a.f.keySet()) {
                if (!this.a.g.containsKey(cVar)) {
                    arrayList.add(this.a.f.get(cVar));
                } else if (p()) {
                    k();
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f3525u.add(c1.a().submit(new l0(this, arrayList)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(int i) {
        if (this.g == i) {
            return true;
        }
        Log.w("GACConnecting", this.a.n.u());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        int i2 = this.h;
        StringBuilder sb = new StringBuilder(33);
        sb.append("mRemainingConnections=");
        sb.append(i2);
        Log.w("GACConnecting", sb.toString());
        String strR = r(this.g);
        String strR2 = r(i);
        StringBuilder sb2 = new StringBuilder(strR.length() + 70 + strR2.length());
        sb2.append("GoogleApiClient connecting is in step ");
        sb2.append(strR);
        sb2.append(" but received callback for step ");
        sb2.append(strR2);
        Log.e("GACConnecting", sb2.toString(), new Exception());
        l(new com.google.android.gms.common.b(8, null));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p() {
        int i = this.h - 1;
        this.h = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            Log.w("GACConnecting", this.a.n.u());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            l(new com.google.android.gms.common.b(8, null));
            return false;
        }
        com.google.android.gms.common.b bVar = this.f3523e;
        if (bVar == null) {
            return true;
        }
        this.a.m = this.f;
        l(bVar);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(com.google.android.gms.common.b bVar) {
        return this.l && !bVar.T();
    }

    private static final String r(int i) {
        return i != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    static /* bridge */ /* synthetic */ Set y(s0 s0Var) {
        com.google.android.gms.common.internal.e eVar = s0Var.r;
        if (eVar == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(eVar.g());
        Map<com.google.android.gms.common.api.a<?>, com.google.android.gms.common.internal.e0> mapK = s0Var.r.k();
        for (com.google.android.gms.common.api.a<?> aVar : mapK.keySet()) {
            if (!s0Var.a.g.containsKey(aVar.b())) {
                hashSet.addAll(mapK.get(aVar).a);
            }
        }
        return hashSet;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void a(Bundle bundle) {
        if (o(1)) {
            if (bundle != null) {
                this.i.putAll(bundle);
            }
            if (p()) {
                k();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void b() {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void c(com.google.android.gms.common.b bVar, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        if (o(1)) {
            m(bVar, aVar, z);
            if (p()) {
                k();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void d(int i) {
        l(new com.google.android.gms.common.b(8, null));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.common.api.a$f, p1.c.a.c.e.g] */
    @Override // com.google.android.gms.common.api.internal.y0
    public final void e() {
        this.a.g.clear();
        this.m = false;
        o0 o0Var = null;
        this.f3523e = null;
        this.g = 0;
        this.l = true;
        this.n = false;
        this.p = false;
        HashMap map = new HashMap();
        boolean z = false;
        for (com.google.android.gms.common.api.a<?> aVar : this.s.keySet()) {
            com.google.android.gms.common.api.a.f fVar = this.a.f.get(aVar.b());
            com.google.android.gms.common.internal.r.k(fVar);
            com.google.android.gms.common.api.a.f fVar2 = fVar;
            z |= aVar.c().b() == 1;
            boolean zBooleanValue = this.s.get(aVar).booleanValue();
            if (fVar2.s()) {
                this.m = true;
                if (zBooleanValue) {
                    this.j.add(aVar.b());
                } else {
                    this.l = false;
                }
            }
            map.put(fVar2, new h0(this, aVar, zBooleanValue));
        }
        if (z) {
            this.m = false;
        }
        if (this.m) {
            com.google.android.gms.common.internal.r.k(this.r);
            com.google.android.gms.common.internal.r.k(this.f3524t);
            this.r.l(Integer.valueOf(System.identityHashCode(this.a.n)));
            p0 p0Var = new p0(this, o0Var);
            com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> abstractC0221a = this.f3524t;
            Context context = this.c;
            Looper looperL = this.a.n.l();
            com.google.android.gms.common.internal.e eVar = this.r;
            this.k = abstractC0221a.c(context, looperL, eVar, eVar.h(), p0Var, p0Var);
        }
        this.h = this.a.f.size();
        this.f3525u.add(c1.a().submit(new k0(this, map)));
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T f(T t2) {
        this.a.n.h.add(t2);
        return t2;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final boolean g() {
        J();
        j(true);
        this.a.p(null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T h(T t2) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
