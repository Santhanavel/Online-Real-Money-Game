package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.google.android.gms.common.internal.safeparcel.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<h> CREATOR = new h0();
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3825b;
    private final boolean c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3826e;
    private final boolean f;

    public h(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.f3825b = z2;
        this.c = z3;
        this.d = z4;
        this.f3826e = z5;
        this.f = z6;
    }

    public boolean G() {
        return this.f;
    }

    public boolean H() {
        return this.c;
    }

    public boolean L() {
        return this.d;
    }

    public boolean T() {
        return this.a;
    }

    public boolean a0() {
        return this.f3826e;
    }

    public boolean i0() {
        return this.f3825b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 1, T());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 2, i0());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 3, H());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 4, L());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 5, a0());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 6, G());
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
