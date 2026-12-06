package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        int iS = 0;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                zL = SafeParcelReader.l(parcel, iQ);
            } else if (iK == 2) {
                zL2 = SafeParcelReader.l(parcel, iQ);
            } else if (iK == 3) {
                zL3 = SafeParcelReader.l(parcel, iQ);
            } else if (iK == 4) {
                iS2 = SafeParcelReader.s(parcel, iQ);
            } else if (iK != 1000) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                iS = SafeParcelReader.s(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new CredentialPickerConfig(iS, zL, zL2, zL3, iS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new CredentialPickerConfig[i];
    }
}
