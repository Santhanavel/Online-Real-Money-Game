package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class o extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<o> CREATOR = new p0();
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3588b;
    private final int c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3589e;
    private final String f;
    private final String g;
    private final int h;
    private final int i;

    public o(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.f3588b = i2;
        this.c = i3;
        this.d = j;
        this.f3589e = j2;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 2, this.f3588b);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 3, this.c);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 4, this.d);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 5, this.f3589e);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 6, this.f, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 7, this.g, false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 8, this.h);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 9, this.i);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
