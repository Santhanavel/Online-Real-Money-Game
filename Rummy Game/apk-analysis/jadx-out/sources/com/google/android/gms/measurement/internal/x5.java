package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x5 implements Callable {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4038b;
    final /* synthetic */ String c;
    final /* synthetic */ j6 d;

    x5(j6 j6Var, String str, String str2, String str3) {
        this.d = j6Var;
        this.a = str;
        this.f4038b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        this.d.a.e();
        return this.d.a.U().a0(this.a, this.f4038b, this.c);
    }
}
