package com.google.firebase.dynamiclinks.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;

/* JADX INFO: compiled from: DynamicLinksClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends com.google.android.gms.common.internal.h<i> {
    public f(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar) {
        super(context, looper, 131, eVar, bVar, cVar);
    }

    @Override // com.google.android.gms.common.internal.c
    protected String I() {
        return "com.google.firebase.dynamiclinks.internal.IDynamicLinksService";
    }

    @Override // com.google.android.gms.common.internal.c
    protected String J() {
        return "com.google.firebase.dynamiclinks.service.START";
    }

    @Override // com.google.android.gms.common.internal.c
    public boolean W() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public int m() {
        return 12451000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.c
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public i w(IBinder iBinder) {
        return i.a.j(iBinder);
    }

    void r0(h.a aVar, Bundle bundle) {
        try {
            ((i) H()).v(aVar, bundle);
        } catch (RemoteException unused) {
        }
    }

    void s0(h.a aVar, String str) {
        try {
            ((i) H()).Z0(aVar, str);
        } catch (RemoteException unused) {
        }
    }
}
