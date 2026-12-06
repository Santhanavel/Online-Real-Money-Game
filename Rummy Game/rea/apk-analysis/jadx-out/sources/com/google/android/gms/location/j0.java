package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 implements Parcelable.Creator<i0> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ i0 createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        long jT = -1;
        long jT2 = -1;
        int iS = 1;
        int iS2 = 1;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                iS = SafeParcelReader.s(parcel, iQ);
            } else if (iK == 2) {
                iS2 = SafeParcelReader.s(parcel, iQ);
            } else if (iK == 3) {
                jT = SafeParcelReader.t(parcel, iQ);
            } else if (iK != 4) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                jT2 = SafeParcelReader.t(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new i0(iS, iS2, jT, jT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ i0[] newArray(int i) {
        return new i0[i];
    }
}
