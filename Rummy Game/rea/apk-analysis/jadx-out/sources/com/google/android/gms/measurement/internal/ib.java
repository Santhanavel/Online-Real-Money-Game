package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ib implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = "";
        String strE2 = strE;
        long jT = 0;
        long jT2 = 0;
        long jT3 = 0;
        long jT4 = 0;
        long jT5 = 0;
        String strE3 = null;
        String strE4 = null;
        String strE5 = null;
        String strE6 = null;
        String strE7 = null;
        String strE8 = null;
        String strE9 = null;
        Boolean boolM = null;
        ArrayList<String> arrayListG = null;
        String strE10 = null;
        String strE11 = null;
        long jT6 = -2147483648L;
        boolean zL = true;
        boolean zL2 = false;
        int iS = 0;
        boolean zL3 = true;
        boolean zL4 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 2:
                    strE3 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 3:
                    strE4 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 4:
                    strE5 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 5:
                    strE6 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 6:
                    jT = SafeParcelReader.t(parcel, iQ);
                    break;
                case 7:
                    jT2 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 8:
                    strE7 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 9:
                    zL = SafeParcelReader.l(parcel, iQ);
                    break;
                case 10:
                    zL2 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 11:
                    jT6 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 12:
                    strE8 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 13:
                    jT3 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 14:
                    jT4 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 15:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 16:
                    zL3 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 17:
                case 20:
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
                case 18:
                    zL4 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 19:
                    strE9 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 21:
                    boolM = SafeParcelReader.m(parcel, iQ);
                    break;
                case 22:
                    jT5 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 23:
                    arrayListG = SafeParcelReader.g(parcel, iQ);
                    break;
                case 24:
                    strE10 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 25:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 26:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 27:
                    strE11 = SafeParcelReader.e(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new hb(strE3, strE4, strE5, strE6, jT, jT2, strE7, zL, zL2, jT6, strE8, jT3, jT4, iS, zL3, zL4, strE9, boolM, jT5, arrayListG, strE10, strE, strE2, strE11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hb[i];
    }
}
