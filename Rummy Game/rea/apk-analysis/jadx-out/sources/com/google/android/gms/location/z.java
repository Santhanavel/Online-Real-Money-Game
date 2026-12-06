package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.reactnativecommunity.webview.RNCWebViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        long jT = 0;
        i0[] i0VarArr = null;
        int iS = RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
        int iS2 = 1;
        int iS3 = 1;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                iS2 = SafeParcelReader.s(parcel, iQ);
            } else if (iK == 2) {
                iS3 = SafeParcelReader.s(parcel, iQ);
            } else if (iK == 3) {
                jT = SafeParcelReader.t(parcel, iQ);
            } else if (iK == 4) {
                iS = SafeParcelReader.s(parcel, iQ);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                i0VarArr = (i0[]) SafeParcelReader.h(parcel, iQ, i0.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new LocationAvailability(iS, iS2, iS3, jT, i0VarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability[] newArray(int i) {
        return new LocationAvailability[i];
    }
}
