package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d5 extends v8 implements y9 {
    private static final d5 zza;
    private z8 zze = v8.o();
    private z8 zzf = v8.o();
    private a9 zzg = v8.q();
    private a9 zzh = v8.q();

    static {
        d5 d5Var = new d5();
        zza = d5Var;
        v8.u(d5.class, d5Var);
    }

    private d5() {
    }

    public static c5 C() {
        return (c5) zza.k();
    }

    public static d5 E() {
        return zza;
    }

    static /* synthetic */ void K(d5 d5Var, Iterable iterable) {
        z8 z8Var = d5Var.zze;
        if (!z8Var.E()) {
            d5Var.zze = v8.p(z8Var);
        }
        i7.h(iterable, d5Var.zze);
    }

    static /* synthetic */ void M(d5 d5Var, Iterable iterable) {
        z8 z8Var = d5Var.zzf;
        if (!z8Var.E()) {
            d5Var.zzf = v8.p(z8Var);
        }
        i7.h(iterable, d5Var.zzf);
    }

    static /* synthetic */ void O(d5 d5Var, Iterable iterable) {
        d5Var.V();
        i7.h(iterable, d5Var.zzg);
    }

    static /* synthetic */ void Q(d5 d5Var, int i) {
        d5Var.V();
        d5Var.zzg.remove(i);
    }

    static /* synthetic */ void R(d5 d5Var, Iterable iterable) {
        d5Var.W();
        i7.h(iterable, d5Var.zzh);
    }

    static /* synthetic */ void U(d5 d5Var, int i) {
        d5Var.W();
        d5Var.zzh.remove(i);
    }

    private final void V() {
        a9 a9Var = this.zzg;
        if (a9Var.E()) {
            return;
        }
        this.zzg = v8.r(a9Var);
    }

    private final void W() {
        a9 a9Var = this.zzh;
        if (a9Var.E()) {
            return;
        }
        this.zzh = v8.r(a9Var);
    }

    public final int A() {
        return this.zze.size();
    }

    public final l4 B(int i) {
        return (l4) this.zzg.get(i);
    }

    public final f5 F(int i) {
        return (f5) this.zzh.get(i);
    }

    public final List G() {
        return this.zzg;
    }

    public final List H() {
        return this.zzf;
    }

    public final List I() {
        return this.zzh;
    }

    public final List J() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", l4.class, "zzh", f5.class});
        }
        if (i2 == 3) {
            return new d5();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new c5(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzg.size();
    }

    public final int y() {
        return this.zzf.size();
    }

    public final int z() {
        return this.zzh.size();
    }
}
