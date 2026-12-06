package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<d> CREATOR = new e();
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3867b;
    public xa c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3868e;
    public String f;
    public final w g;
    public long h;
    public w i;
    public final long j;
    public final w k;

    d(d dVar) {
        com.google.android.gms.common.internal.r.k(dVar);
        this.a = dVar.a;
        this.f3867b = dVar.f3867b;
        this.c = dVar.c;
        this.d = dVar.d;
        this.f3868e = dVar.f3868e;
        this.f = dVar.f;
        this.g = dVar.g;
        this.h = dVar.h;
        this.i = dVar.i;
        this.j = dVar.j;
        this.k = dVar.k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, this.a, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 3, this.f3867b, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 4, this.c, i, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 5, this.d);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 6, this.f3868e);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 7, this.f, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 8, this.g, i, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 9, this.h);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 10, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 11, this.j);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 12, this.k, i, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    d(String str, String str2, xa xaVar, long j, boolean z, String str3, w wVar, long j2, w wVar2, long j3, w wVar3) {
        this.a = str;
        this.f3867b = str2;
        this.c = xaVar;
        this.d = j;
        this.f3868e = z;
        this.f = str3;
        this.g = wVar;
        this.h = j2;
        this.i = wVar2;
        this.j = j3;
        this.k = wVar3;
    }
}
