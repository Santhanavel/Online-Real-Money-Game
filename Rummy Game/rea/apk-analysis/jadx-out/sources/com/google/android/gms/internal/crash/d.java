package com.google.android.gms.internal.crash;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.firebase.crash.FirebaseCrash;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends c {
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3647e;
    private final Bundle f;

    public d(Context context, FirebaseCrash.a aVar, String str, long j, Bundle bundle) {
        super(context, aVar);
        this.d = str;
        this.f3647e = j;
        this.f = bundle;
    }

    @Override // com.google.android.gms.internal.crash.c
    protected final String a() {
        return "Failed to log analytics event";
    }

    @Override // com.google.android.gms.internal.crash.c
    protected final void c(k kVar) throws RemoteException {
        kVar.o1(this.d, this.f3647e, this.f);
    }

    @Override // com.google.android.gms.internal.crash.c
    protected final boolean d() {
        return true;
    }
}
