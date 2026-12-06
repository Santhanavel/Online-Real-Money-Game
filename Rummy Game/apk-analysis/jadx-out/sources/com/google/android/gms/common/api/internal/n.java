package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n<A extends com.google.android.gms.common.api.a.b, L> {
    private final j<L> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.d[] f3510b;
    private final boolean c;
    private final int d;

    protected n(j<L> jVar, com.google.android.gms.common.d[] dVarArr, boolean z, int i) {
        this.a = jVar;
        this.f3510b = dVarArr;
        this.c = z;
        this.d = i;
    }

    public void a() {
        this.a.a();
    }

    public j.a<L> b() {
        return this.a.b();
    }

    public com.google.android.gms.common.d[] c() {
        return this.f3510b;
    }

    protected abstract void d(A a, com.google.android.gms.tasks.f<Void> fVar) throws RemoteException;

    public final int e() {
        return this.d;
    }

    public final boolean f() {
        return this.c;
    }
}
