package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 implements Parcelable.Creator<o> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ o createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        String strE2 = null;
        long jT = 0;
        long jT2 = 0;
        int iS = 0;
        int iS2 = 0;
        int iS3 = 0;
        int iS4 = 0;
        int iS5 = -1;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 2:
                    iS2 = SafeParcelReader.s(parcel, iQ);
                    break;
                case 3:
                    iS3 = SafeParcelReader.s(parcel, iQ);
                    break;
                case 4:
                    jT = SafeParcelReader.t(parcel, iQ);
                    break;
                case 5:
                    jT2 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 6:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 7:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 8:
                    iS4 = SafeParcelReader.s(parcel, iQ);
                    break;
                case 9:
                    iS5 = SafeParcelReader.s(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new o(iS, iS2, iS3, jT, jT2, strE, strE2, iS4, iS5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ o[] newArray(int i) {
        return new o[i];
    }
}
