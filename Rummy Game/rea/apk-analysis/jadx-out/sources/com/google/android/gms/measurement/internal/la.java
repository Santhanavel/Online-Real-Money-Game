package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class la implements h4 {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ua f3939b;

    la(ua uaVar, String str) {
        this.f3939b = uaVar;
        this.a = str;
    }

    @Override // com.google.android.gms.measurement.internal.h4
    public final void a(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.f3939b.o(i, th, bArr, this.a);
    }
}
