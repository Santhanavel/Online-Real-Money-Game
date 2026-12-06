package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.tasks.p;

/* JADX INFO: loaded from: classes2.dex */
final class i extends h<ReviewInfo> {
    i(j jVar, p pVar) {
        super(jVar, new com.google.android.play.core.internal.g("OnRequestInstallCallback"), pVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.review.h, com.google.android.play.core.internal.e
    public final void v0(Bundle bundle) throws RemoteException {
        super.v0(bundle);
        this.f4403b.e((T) ReviewInfo.b((PendingIntent) bundle.get("confirmation_intent")));
    }
}
