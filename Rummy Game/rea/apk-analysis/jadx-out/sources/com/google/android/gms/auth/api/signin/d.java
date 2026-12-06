package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Parcelable.Creator<GoogleSignInAccount> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GoogleSignInAccount createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        String strE2 = null;
        String strE3 = null;
        String strE4 = null;
        Uri uri = null;
        String strE5 = null;
        String strE6 = null;
        ArrayList arrayListI = null;
        String strE7 = null;
        String strE8 = null;
        long jT = 0;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 2:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 3:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 4:
                    strE3 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 5:
                    strE4 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 6:
                    uri = (Uri) SafeParcelReader.d(parcel, iQ, Uri.CREATOR);
                    break;
                case 7:
                    strE5 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 8:
                    jT = SafeParcelReader.t(parcel, iQ);
                    break;
                case 9:
                    strE6 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 10:
                    arrayListI = SafeParcelReader.i(parcel, iQ, Scope.CREATOR);
                    break;
                case 11:
                    strE7 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 12:
                    strE8 = SafeParcelReader.e(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new GoogleSignInAccount(iS, strE, strE2, strE3, strE4, uri, strE5, jT, strE6, arrayListI, strE7, strE8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInAccount[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
