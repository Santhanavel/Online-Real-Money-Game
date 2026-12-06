package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v<A extends com.google.android.gms.common.api.a.b, L> {
    private final j.a<L> a;

    protected v(j.a<L> aVar) {
        this.a = aVar;
    }

    public j.a<L> a() {
        return this.a;
    }

    protected abstract void b(A a, com.google.android.gms.tasks.f<Boolean> fVar) throws RemoteException;
}
