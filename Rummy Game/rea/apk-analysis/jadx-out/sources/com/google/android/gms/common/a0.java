package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements Parcelable.Creator<z> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ z createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        IBinder iBinderR = null;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                strE = SafeParcelReader.e(parcel, iQ);
            } else if (iK == 2) {
                zL = SafeParcelReader.l(parcel, iQ);
            } else if (iK == 3) {
                zL2 = SafeParcelReader.l(parcel, iQ);
            } else if (iK == 4) {
                iBinderR = SafeParcelReader.r(parcel, iQ);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                zL3 = SafeParcelReader.l(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new z(strE, zL, zL2, iBinderR, zL3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ z[] newArray(int i) {
        return new z[i];
    }
}
