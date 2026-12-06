package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        long jT = 0;
        long jT2 = 0;
        long jT3 = 0;
        String strE = null;
        String strE2 = null;
        xa xaVar = null;
        String strE3 = null;
        w wVar = null;
        w wVar2 = null;
        w wVar3 = null;
        boolean zL = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 2:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 3:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 4:
                    xaVar = (xa) SafeParcelReader.d(parcel, iQ, xa.CREATOR);
                    break;
                case 5:
                    jT = SafeParcelReader.t(parcel, iQ);
                    break;
                case 6:
                    zL = SafeParcelReader.l(parcel, iQ);
                    break;
                case 7:
                    strE3 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 8:
                    wVar = (w) SafeParcelReader.d(parcel, iQ, w.CREATOR);
                    break;
                case 9:
                    jT2 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 10:
                    wVar2 = (w) SafeParcelReader.d(parcel, iQ, w.CREATOR);
                    break;
                case 11:
                    jT3 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 12:
                    wVar3 = (w) SafeParcelReader.d(parcel, iQ, w.CREATOR);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new d(strE, strE2, xaVar, jT, zL, strE3, wVar, jT2, wVar2, jT3, wVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new d[i];
    }
}
