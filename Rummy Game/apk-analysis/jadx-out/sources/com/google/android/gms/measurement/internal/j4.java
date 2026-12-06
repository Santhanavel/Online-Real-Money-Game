package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class j4 implements Runnable {
    private final h4 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3922b;
    private final Throwable c;
    private final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3923e;
    private final Map f;

    /* synthetic */ j4(String str, h4 h4Var, int i, Throwable th, byte[] bArr, Map map, i4 i4Var) {
        com.google.android.gms.common.internal.r.k(h4Var);
        this.a = h4Var;
        this.f3922b = i;
        this.c = th;
        this.d = bArr;
        this.f3923e = str;
        this.f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.f3923e, this.f3922b, this.c, this.d, this.f);
    }
}
