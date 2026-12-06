package com.google.firebase.crash;

import com.google.android.gms.internal.crash.k;

/* JADX INFO: loaded from: classes2.dex */
final class e implements j {
    private final FirebaseCrash a;

    e(FirebaseCrash firebaseCrash) {
        this.a = firebaseCrash;
    }

    @Override // com.google.firebase.crash.j
    public final void a(k kVar) {
        this.a.c(kVar);
    }

    @Override // com.google.firebase.crash.j
    public final void h() {
        this.a.c(null);
    }
}
