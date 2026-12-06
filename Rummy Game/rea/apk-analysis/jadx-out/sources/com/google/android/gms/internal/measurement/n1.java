package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<n1> CREATOR = new o1();
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3735b;
    public final boolean c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3736e;
    public final String f;
    public final Bundle g;
    public final String h;

    public n1(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.a = j;
        this.f3735b = j2;
        this.c = z;
        this.d = str;
        this.f3736e = str2;
        this.f = str3;
        this.g = bundle;
        this.h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 2, this.f3735b);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 3, this.c);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 4, this.d, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 5, this.f3736e, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 6, this.f, false);
        com.google.android.gms.common.internal.safeparcel.b.e(parcel, 7, this.g, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 8, this.h, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
