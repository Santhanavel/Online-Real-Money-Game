package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class d0 extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<d0> CREATOR = new e0();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3821b;
    private final String c;

    d0(String str, String str2, String str3) {
        this.c = str;
        this.a = str2;
        this.f3821b = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 1, this.a, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, this.f3821b, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 5, this.c, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
