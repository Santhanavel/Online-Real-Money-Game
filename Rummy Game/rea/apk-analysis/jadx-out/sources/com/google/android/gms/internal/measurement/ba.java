package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ba implements ia {
    private final x9 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final za f3670b;
    private final boolean c;
    private final j8 d;

    private ba(za zaVar, j8 j8Var, x9 x9Var) {
        this.f3670b = zaVar;
        this.c = j8Var.c(x9Var);
        this.d = j8Var;
        this.a = x9Var;
    }

    static ba j(za zaVar, j8 j8Var, x9 x9Var) {
        return new ba(zaVar, j8Var, x9Var);
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final void a(Object obj) {
        this.f3670b.g(obj);
        this.d.b(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final void b(Object obj, byte[] bArr, int i, int i2, l7 l7Var) throws IOException {
        v8 v8Var = (v8) obj;
        if (v8Var.zzc == ab.c()) {
            v8Var.zzc = ab.e();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final boolean c(Object obj) {
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final int d(Object obj) {
        int iHashCode = this.f3670b.c(obj).hashCode();
        if (!this.c) {
            return iHashCode;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final int e(Object obj) {
        za zaVar = this.f3670b;
        int iB = zaVar.b(zaVar.c(obj));
        if (!this.c) {
            return iB;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final Object f() {
        return this.a.b().y0();
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final void g(Object obj, Object obj2) {
        ka.f(this.f3670b, obj, obj2);
        if (this.c) {
            ka.e(this.d, obj, obj2);
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final void h(Object obj, qb qbVar) throws IOException {
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final boolean i(Object obj, Object obj2) {
        if (!this.f3670b.c(obj).equals(this.f3670b.c(obj2))) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        this.d.a(obj);
        throw null;
    }
}
