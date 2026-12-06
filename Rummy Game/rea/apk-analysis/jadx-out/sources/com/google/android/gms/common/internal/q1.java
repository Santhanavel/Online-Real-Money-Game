package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q1 implements Parcelable.Creator<f> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ f createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        t tVar = null;
        int[] iArrC = null;
        int[] iArrC2 = null;
        boolean zL = false;
        boolean zL2 = false;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    tVar = (t) SafeParcelReader.d(parcel, iQ, t.CREATOR);
                    break;
                case 2:
                    zL = SafeParcelReader.l(parcel, iQ);
                    break;
                case 3:
                    zL2 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 4:
                    iArrC = SafeParcelReader.c(parcel, iQ);
                    break;
                case 5:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 6:
                    iArrC2 = SafeParcelReader.c(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new f(tVar, zL, zL2, iArrC, iS, iArrC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ f[] newArray(int i) {
        return new f[i];
    }
}
