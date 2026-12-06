package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class d6 implements Callable {
    final /* synthetic */ w a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3869b;
    final /* synthetic */ j6 c;

    d6(j6 j6Var, w wVar, String str) {
        this.c = j6Var;
        this.a = wVar;
        this.f3869b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        this.c.a.e();
        this.c.a.b0().h();
        q5.t();
        throw null;
    }
}
