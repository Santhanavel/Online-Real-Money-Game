package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<o1> CREATOR = new p1();
    Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.gms.common.d[] f3591b;
    int c;
    f d;

    public o1() {
    }

    o1(Bundle bundle, com.google.android.gms.common.d[] dVarArr, int i, f fVar) {
        this.a = bundle;
        this.f3591b = dVarArr;
        this.c = i;
        this.d = fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.e(parcel, 1, this.a, false);
        com.google.android.gms.common.internal.safeparcel.b.s(parcel, 2, this.f3591b, i, false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 3, this.c);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 4, this.d, i, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
