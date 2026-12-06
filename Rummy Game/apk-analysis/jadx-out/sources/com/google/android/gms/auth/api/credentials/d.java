package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        CredentialPickerConfig credentialPickerConfig = null;
        String[] strArrF = null;
        String strE = null;
        String strE2 = null;
        int iS = 0;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK != 1000) {
                switch (iK) {
                    case 1:
                        credentialPickerConfig = (CredentialPickerConfig) SafeParcelReader.d(parcel, iQ, CredentialPickerConfig.CREATOR);
                        break;
                    case 2:
                        zL = SafeParcelReader.l(parcel, iQ);
                        break;
                    case 3:
                        zL2 = SafeParcelReader.l(parcel, iQ);
                        break;
                    case 4:
                        strArrF = SafeParcelReader.f(parcel, iQ);
                        break;
                    case 5:
                        zL3 = SafeParcelReader.l(parcel, iQ);
                        break;
                    case 6:
                        strE = SafeParcelReader.e(parcel, iQ);
                        break;
                    case 7:
                        strE2 = SafeParcelReader.e(parcel, iQ);
                        break;
                    default:
                        SafeParcelReader.w(parcel, iQ);
                        break;
                }
            } else {
                iS = SafeParcelReader.s(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new HintRequest(iS, credentialPickerConfig, zL, zL2, strArrF, zL3, strE, strE2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new HintRequest[i];
    }
}
