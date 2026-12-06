package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c4 {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3858b;
    private final boolean c;
    final /* synthetic */ f4 d;

    c4(f4 f4Var, int i, boolean z, boolean z2) {
        this.d = f4Var;
        this.a = i;
        this.f3858b = z;
        this.c = z2;
    }

    public final void a(String str) {
        this.d.F(this.a, this.f3858b, this.c, str, null, null, null);
    }

    public final void b(String str, Object obj) {
        this.d.F(this.a, this.f3858b, this.c, str, obj, null, null);
    }

    public final void c(String str, Object obj, Object obj2) {
        this.d.F(this.a, this.f3858b, this.c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.d.F(this.a, this.f3858b, this.c, str, obj, obj2, obj3);
    }
}
