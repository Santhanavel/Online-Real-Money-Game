package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 implements Parcelable.Creator<o1> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ o1 createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Bundle bundleA = null;
        com.google.android.gms.common.d[] dVarArr = null;
        f fVar = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                bundleA = SafeParcelReader.a(parcel, iQ);
            } else if (iK == 2) {
                dVarArr = (com.google.android.gms.common.d[]) SafeParcelReader.h(parcel, iQ, com.google.android.gms.common.d.CREATOR);
            } else if (iK == 3) {
                iS = SafeParcelReader.s(parcel, iQ);
            } else if (iK != 4) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                fVar = (f) SafeParcelReader.d(parcel, iQ, f.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new o1(bundleA, dVarArr, iS, fVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ o1[] newArray(int i) {
        return new o1[i];
    }
}
