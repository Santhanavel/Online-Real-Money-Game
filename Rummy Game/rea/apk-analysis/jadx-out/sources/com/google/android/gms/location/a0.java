package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        long jT = 3600000;
        long jT2 = 600000;
        long jT3 = Long.MAX_VALUE;
        long jT4 = 0;
        int iS = 102;
        boolean zL = false;
        int iS2 = Integer.MAX_VALUE;
        float fO = 0.0f;
        boolean zL2 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 2:
                    jT = SafeParcelReader.t(parcel, iQ);
                    break;
                case 3:
                    jT2 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 4:
                    zL = SafeParcelReader.l(parcel, iQ);
                    break;
                case 5:
                    jT3 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 6:
                    iS2 = SafeParcelReader.s(parcel, iQ);
                    break;
                case 7:
                    fO = SafeParcelReader.o(parcel, iQ);
                    break;
                case 8:
                    jT4 = SafeParcelReader.t(parcel, iQ);
                    break;
                case 9:
                    zL2 = SafeParcelReader.l(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new LocationRequest(iS, jT, jT2, zL, jT3, iS2, fO, jT4, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest[] newArray(int i) {
        return new LocationRequest[i];
    }
}
