package com.google.firebase.dynamiclinks.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: WarningImplCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public class l implements Parcelable.Creator<j.a> {
    static void c(j.a aVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, aVar.G(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j.a createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            if (SafeParcelReader.k(iQ) != 2) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                strE = SafeParcelReader.e(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new j.a(strE);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j.a[] newArray(int i) {
        return new j.a[i];
    }
}
