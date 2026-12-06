package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class gb extends ib {
    gb(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(k(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(j(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final void c(Object obj, long j, boolean z) {
        if (jb.h) {
            jb.d(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            jb.e(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final void d(Object obj, long j, byte b2) {
        if (jb.h) {
            jb.d(obj, j, b2);
        } else {
            jb.e(obj, j, b2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final void e(Object obj, long j, double d) {
        o(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final void f(Object obj, long j, float f) {
        n(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final boolean g(Object obj, long j) {
        return jb.h ? jb.y(obj, j) : jb.z(obj, j);
    }
}
