package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class x implements com.google.android.gms.common.api.e.a {
    final /* synthetic */ BasePendingResult a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z f3539b;

    x(z zVar, BasePendingResult basePendingResult) {
        this.f3539b = zVar;
        this.a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.e.a
    public final void a(Status status) {
        this.f3539b.a.remove(this.a);
    }
}
