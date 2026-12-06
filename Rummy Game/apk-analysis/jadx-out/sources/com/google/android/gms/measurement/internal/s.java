package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s {
    final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f4000b;
    final long c;
    final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f4001e;
    final long f;
    final long g;
    final Long h;
    final Long i;
    final Long j;
    final Boolean k;

    s(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.g(str2);
        com.google.android.gms.common.internal.r.a(j >= 0);
        com.google.android.gms.common.internal.r.a(j2 >= 0);
        com.google.android.gms.common.internal.r.a(j3 >= 0);
        com.google.android.gms.common.internal.r.a(j5 >= 0);
        this.a = str;
        this.f4000b = str2;
        this.c = j;
        this.d = j2;
        this.f4001e = j3;
        this.f = j4;
        this.g = j5;
        this.h = l;
        this.i = l2;
        this.j = l3;
        this.k = bool;
    }

    final s a(Long l, Long l2, Boolean bool) {
        return new s(this.a, this.f4000b, this.c, this.d, this.f4001e, this.f, this.g, this.h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }

    final s b(long j, long j2) {
        return new s(this.a, this.f4000b, this.c, this.d, this.f4001e, this.f, j, Long.valueOf(j2), this.i, this.j, this.k);
    }

    final s c(long j) {
        return new s(this.a, this.f4000b, this.c, this.d, this.f4001e, j, this.g, this.h, this.i, this.j, this.k);
    }
}
