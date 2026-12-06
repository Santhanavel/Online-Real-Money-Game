package com.google.android.gms.internal.crash;

import android.content.Context;
import android.os.RemoteException;
import com.google.firebase.crash.FirebaseCrash;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends c {
    private final String d;

    public h(Context context, FirebaseCrash.a aVar, String str) {
        super(context, aVar);
        this.d = str;
    }

    @Override // com.google.android.gms.internal.crash.c
    protected final String a() {
        String strValueOf = String.valueOf(this.d);
        return strValueOf.length() != 0 ? "Failed to set InstanceId to ".concat(strValueOf) : new String("Failed to set InstanceId to ");
    }

    @Override // com.google.android.gms.internal.crash.c
    protected final void c(k kVar) throws RemoteException {
        kVar.d(this.d);
    }
}
