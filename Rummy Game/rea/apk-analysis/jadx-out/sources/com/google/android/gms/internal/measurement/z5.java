package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class z5 extends ContentObserver {
    final /* synthetic */ a6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z5(a6 a6Var, Handler handler) {
        super(null);
        this.a = a6Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.f();
    }
}
