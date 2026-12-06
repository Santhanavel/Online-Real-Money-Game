package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h<T extends IInterface> extends c<T> implements com.google.android.gms.common.api.a.f, m0 {
    private final e D;
    private final Set<Scope> E;
    private final Account F;

    @Deprecated
    protected h(Context context, Looper looper, int i, e eVar, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar) {
        this(context, looper, i, eVar, (com.google.android.gms.common.api.internal.f) bVar, (com.google.android.gms.common.api.internal.m) cVar);
    }

    private final Set<Scope> p0(Set<Scope> set) {
        o0(set);
        Iterator<Scope> it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return set;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Executor A() {
        return null;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Set<Scope> G() {
        return this.E;
    }

    @Override // com.google.android.gms.common.api.a.f
    public Set<Scope> c() {
        return s() ? this.E : Collections.emptySet();
    }

    protected final e n0() {
        return this.D;
    }

    protected Set<Scope> o0(Set<Scope> set) {
        return set;
    }

    @Override // com.google.android.gms.common.internal.c
    public final Account y() {
        return this.F;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected h(Context context, Looper looper, int i, e eVar, com.google.android.gms.common.api.internal.f fVar, com.google.android.gms.common.api.internal.m mVar) {
        i iVarB = i.b(context);
        com.google.android.gms.common.e eVarR = com.google.android.gms.common.e.r();
        r.k(fVar);
        r.k(mVar);
        this(context, looper, iVarB, eVarR, i, eVar, fVar, mVar);
    }

    protected h(Context context, Looper looper, i iVar, com.google.android.gms.common.e eVar, int i, e eVar2, com.google.android.gms.common.api.internal.f fVar, com.google.android.gms.common.api.internal.m mVar) {
        super(context, looper, iVar, eVar, i, fVar == null ? null : new k0(fVar), mVar == null ? null : new l0(mVar), eVar2.j());
        this.D = eVar2;
        this.F = eVar2.a();
        Set<Scope> setD = eVar2.d();
        p0(setD);
        this.E = setD;
    }
}
