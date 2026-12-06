package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class o1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        long jT = 0;
        long jT2 = 0;
        String strE = null;
        String strE2 = null;
        String strE3 = null;
        Bundle bundleA = null;
        String strE4 = null;
        boolean zL = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    jT = SafeParcelReader.t(parcel, iQ);
                    break;
                case 2:
                    jT2 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 3:
                    zL = SafeParcelReader.l(parcel, iQ);
                    break;
                case 4:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 5:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 6:
                    strE3 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 7:
                    bundleA = SafeParcelReader.a(parcel, iQ);
                    break;
                case 8:
                    strE4 = SafeParcelReader.e(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new n1(jT, jT2, zL, strE, strE2, strE3, bundleA, strE4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new n1[i];
    }
}
