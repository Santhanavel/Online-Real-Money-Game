package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 implements Parcelable.Creator<m0> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ m0 createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        long jT = 50;
        long jT2 = Long.MAX_VALUE;
        boolean zL = true;
        float fO = 0.0f;
        int iS = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                zL = SafeParcelReader.l(parcel, iQ);
            } else if (iK == 2) {
                jT = SafeParcelReader.t(parcel, iQ);
            } else if (iK == 3) {
                fO = SafeParcelReader.o(parcel, iQ);
            } else if (iK == 4) {
                jT2 = SafeParcelReader.t(parcel, iQ);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                iS = SafeParcelReader.s(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new m0(zL, jT, fO, jT2, iS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ m0[] newArray(int i) {
        return new m0[i];
    }
}
