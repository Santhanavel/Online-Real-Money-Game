package com.google.android.gms.auth.api;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.internal.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes2.dex */
final class h extends com.google.android.gms.common.api.a.AbstractC0221a<com.google.android.gms.internal.auth.b, c> {
    h() {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0221a
    public final /* bridge */ /* synthetic */ com.google.android.gms.common.api.a.f d(Context context, Looper looper, e eVar, c cVar, com.google.android.gms.common.api.internal.f fVar, m mVar) {
        return new com.google.android.gms.internal.auth.b(context, looper, eVar, cVar, fVar, mVar);
    }
}
