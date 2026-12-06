package com.google.android.gms.internal.crash;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<i> CREATOR = new j();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3649b;

    public i(String str, String str2) {
        this.a = str;
        this.f3649b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, this.a, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 3, this.f3649b, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
