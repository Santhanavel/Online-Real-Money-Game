package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<c0> CREATOR = new d0();
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3553b;
    private final int c;

    c0(boolean z, String str, int i) {
        this.a = z;
        this.f3553b = str;
        this.c = b0.a(i) - 1;
    }

    public final String G() {
        return this.f3553b;
    }

    public final boolean H() {
        return this.a;
    }

    public final int L() {
        return b0.a(this.c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, this.f3553b, false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 3, this.c);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
