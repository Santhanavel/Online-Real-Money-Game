package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: RemoteMessageCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public class w0 implements Parcelable.Creator<v0> {
    static void c(v0 v0Var, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.e(parcel, 2, v0Var.a, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public v0 createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            if (SafeParcelReader.k(iQ) != 2) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                bundleA = SafeParcelReader.a(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new v0(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0[] newArray(int i) {
        return new v0[i];
    }
}
