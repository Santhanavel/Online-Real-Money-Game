package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class c7 implements Runnable {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3861b;
    final /* synthetic */ Object c;
    final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ w7 f3862e;

    c7(w7 w7Var, String str, String str2, Object obj, long j) {
        this.f3862e = w7Var;
        this.a = str;
        this.f3861b = str2;
        this.c = obj;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3862e.O(this.a, this.f3861b, this.c, this.d);
    }
}
