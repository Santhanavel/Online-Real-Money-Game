package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        String strE2 = null;
        Uri uri = null;
        ArrayList arrayListI = null;
        String strE3 = null;
        String strE4 = null;
        String strE5 = null;
        String strE6 = null;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 2:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 3:
                    uri = (Uri) SafeParcelReader.d(parcel, iQ, Uri.CREATOR);
                    break;
                case 4:
                    arrayListI = SafeParcelReader.i(parcel, iQ, IdToken.CREATOR);
                    break;
                case 5:
                    strE3 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 6:
                    strE4 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 7:
                case 8:
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
                case 9:
                    strE5 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 10:
                    strE6 = SafeParcelReader.e(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new Credential(strE, strE2, uri, arrayListI, strE3, strE4, strE5, strE6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Credential[i];
    }
}
