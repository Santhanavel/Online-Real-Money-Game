package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class q2 extends j1 {
    private final com.google.android.gms.measurement.internal.s6 a;

    q2(com.google.android.gms.measurement.internal.s6 s6Var) {
        this.a = s6Var;
    }

    @Override // com.google.android.gms.internal.measurement.k1
    public final int F() {
        return System.identityHashCode(this.a);
    }

    @Override // com.google.android.gms.internal.measurement.k1
    public final void o(String str, String str2, Bundle bundle, long j) {
        this.a.a(str, str2, bundle, j);
    }
}
