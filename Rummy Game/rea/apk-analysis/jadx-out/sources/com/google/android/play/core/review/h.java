package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.tasks.p;

/* JADX INFO: loaded from: classes2.dex */
class h<T> extends com.google.android.play.core.internal.d {
    final com.google.android.play.core.internal.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p<T> f4403b;
    final /* synthetic */ j c;

    h(j jVar, com.google.android.play.core.internal.g gVar, p<T> pVar) {
        this.c = jVar;
        this.a = gVar;
        this.f4403b = pVar;
    }

    @Override // com.google.android.play.core.internal.e
    public void v0(Bundle bundle) throws RemoteException {
        this.c.a.b();
        this.a.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
