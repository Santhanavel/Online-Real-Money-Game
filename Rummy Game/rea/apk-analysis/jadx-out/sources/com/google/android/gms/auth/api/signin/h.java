package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strE2 = "";
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 4) {
                strE = SafeParcelReader.e(parcel, iQ);
            } else if (iK == 7) {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.d(parcel, iQ, GoogleSignInAccount.CREATOR);
            } else if (iK != 8) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                strE2 = SafeParcelReader.e(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new SignInAccount(strE, googleSignInAccount, strE2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SignInAccount[i];
    }
}
