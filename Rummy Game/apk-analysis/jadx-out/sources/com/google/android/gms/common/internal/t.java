package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class t extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<t> CREATOR = new h1();
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3597b;
    private final boolean c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3598e;

    public t(int i, boolean z, boolean z2, int i2, int i3) {
        this.a = i;
        this.f3597b = z;
        this.c = z2;
        this.d = i2;
        this.f3598e = i3;
    }

    public int G() {
        return this.d;
    }

    public int H() {
        return this.f3598e;
    }

    public boolean L() {
        return this.f3597b;
    }

    public boolean T() {
        return this.c;
    }

    public int a0() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, a0());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 2, L());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 3, T());
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 4, G());
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 5, H());
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
