package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class u5 implements Callable {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4017b;
    final /* synthetic */ String c;
    final /* synthetic */ j6 d;

    u5(j6 j6Var, String str, String str2, String str3) {
        this.d = j6Var;
        this.a = str;
        this.f4017b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        this.d.a.e();
        return this.d.a.U().d0(this.a, this.f4017b, this.c);
    }
}
