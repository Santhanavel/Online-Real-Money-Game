package com.google.android.gms.common.internal;

import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class i0 extends j0 {
    final /* synthetic */ Intent a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.api.internal.i f3582b;

    i0(Intent intent, com.google.android.gms.common.api.internal.i iVar, int i) {
        this.a = intent;
        this.f3582b = iVar;
    }

    @Override // com.google.android.gms.common.internal.j0
    public final void a() {
        Intent intent = this.a;
        if (intent != null) {
            this.f3582b.startActivityForResult(intent, 2);
        }
    }
}
