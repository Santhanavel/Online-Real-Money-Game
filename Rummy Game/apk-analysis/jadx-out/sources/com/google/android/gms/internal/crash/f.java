package com.google.android.gms.internal.crash;

import android.content.Context;
import android.os.RemoteException;
import com.google.firebase.crash.FirebaseCrash;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends c {
    private final boolean d;

    public f(Context context, FirebaseCrash.a aVar, boolean z) {
        super(context, aVar);
        this.d = z;
    }

    @Override // com.google.android.gms.internal.crash.c
    protected final String a() {
        boolean z = this.d;
        StringBuilder sb = new StringBuilder(30);
        sb.append("Failed to setAppState to ");
        sb.append(z);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.crash.c
    protected final void c(k kVar) throws RemoteException {
        kVar.l1(this.d);
    }
}
