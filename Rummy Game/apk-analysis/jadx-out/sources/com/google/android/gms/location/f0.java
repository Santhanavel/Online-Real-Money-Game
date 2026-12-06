package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements Parcelable.Creator<e> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ e createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        boolean zL = false;
        ArrayList arrayListI = null;
        d0 d0Var = null;
        boolean zL2 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                arrayListI = SafeParcelReader.i(parcel, iQ, LocationRequest.CREATOR);
            } else if (iK == 2) {
                zL = SafeParcelReader.l(parcel, iQ);
            } else if (iK == 3) {
                zL2 = SafeParcelReader.l(parcel, iQ);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                d0Var = (d0) SafeParcelReader.d(parcel, iQ, d0.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new e(arrayListI, zL, zL2, d0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ e[] newArray(int i) {
        return new e[i];
    }
}
