package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class f extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<f> CREATOR = new q1();
    private final t a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3572b;
    private final boolean c;
    private final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3573e;
    private final int[] f;

    public f(t tVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = tVar;
        this.f3572b = z;
        this.c = z2;
        this.d = iArr;
        this.f3573e = i;
        this.f = iArr2;
    }

    public int G() {
        return this.f3573e;
    }

    public int[] H() {
        return this.d;
    }

    public int[] L() {
        return this.f;
    }

    public boolean T() {
        return this.f3572b;
    }

    public boolean a0() {
        return this.c;
    }

    public final t i0() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 1, this.a, i, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 2, T());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 3, a0());
        com.google.android.gms.common.internal.safeparcel.b.l(parcel, 4, H(), false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 5, G());
        com.google.android.gms.common.internal.safeparcel.b.l(parcel, 6, L(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
