package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t6 implements y3 {
    final /* synthetic */ q5 a;

    t6(u6 u6Var, q5 q5Var) {
        this.a = q5Var;
    }

    @Override // com.google.android.gms.measurement.internal.y3
    public final boolean zza() {
        return this.a.q() && Log.isLoggable(this.a.b().C(), 3);
    }
}
