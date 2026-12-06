package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class hb extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<hb> CREATOR = new ib();
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3910b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3911e;
    public final long f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final long j;
    public final String k;
    public final long l;
    public final long m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final Boolean r;
    public final long s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f3912t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f3913u;
    public final String v;
    public final String w;
    public final String x;

    hb(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11) {
        com.google.android.gms.common.internal.r.g(str);
        this.a = str;
        this.f3910b = true != TextUtils.isEmpty(str2) ? str2 : null;
        this.c = str3;
        this.j = j;
        this.d = str4;
        this.f3911e = j2;
        this.f = j3;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.k = str6;
        this.l = j4;
        this.m = j5;
        this.n = i;
        this.o = z3;
        this.p = z4;
        this.q = str7;
        this.r = bool;
        this.s = j6;
        this.f3912t = list;
        this.f3913u = null;
        this.v = str9;
        this.w = str10;
        this.x = str11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, this.a, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 3, this.f3910b, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 4, this.c, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 5, this.d, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 6, this.f3911e);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 7, this.f);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 8, this.g, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 9, this.h);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 10, this.i);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 11, this.j);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 12, this.k, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 13, this.l);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 14, this.m);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 15, this.n);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 16, this.o);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 18, this.p);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 19, this.q, false);
        com.google.android.gms.common.internal.safeparcel.b.d(parcel, 21, this.r, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 22, this.s);
        com.google.android.gms.common.internal.safeparcel.b.r(parcel, 23, this.f3912t, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 24, this.f3913u, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 25, this.v, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 26, this.w, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 27, this.x, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    hb(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11) {
        this.a = str;
        this.f3910b = str2;
        this.c = str3;
        this.j = j3;
        this.d = str4;
        this.f3911e = j;
        this.f = j2;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.k = str6;
        this.l = j4;
        this.m = j5;
        this.n = i;
        this.o = z3;
        this.p = z4;
        this.q = str7;
        this.r = bool;
        this.s = j6;
        this.f3912t = list;
        this.f3913u = str8;
        this.v = str9;
        this.w = str10;
        this.x = str11;
    }
}
