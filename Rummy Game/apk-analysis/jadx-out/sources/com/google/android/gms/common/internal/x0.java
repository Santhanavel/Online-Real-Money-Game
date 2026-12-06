package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<x0> CREATOR = new y0();
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final IBinder f3604b;
    private final com.google.android.gms.common.b c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3605e;

    x0(int i, IBinder iBinder, com.google.android.gms.common.b bVar, boolean z, boolean z2) {
        this.a = i;
        this.f3604b = iBinder;
        this.c = bVar;
        this.d = z;
        this.f3605e = z2;
    }

    public final com.google.android.gms.common.b G() {
        return this.c;
    }

    public final k H() {
        IBinder iBinder = this.f3604b;
        if (iBinder == null) {
            return null;
        }
        return k.a.k(iBinder);
    }

    public final boolean L() {
        return this.d;
    }

    public final boolean T() {
        return this.f3605e;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.c.equals(x0Var.c) && p.b(H(), x0Var.H());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.j(parcel, 2, this.f3604b, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 3, this.c, i, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 4, this.d);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 5, this.f3605e);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
