package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Parcelable.Creator<GoogleSignInOptions> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GoogleSignInOptions createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        ArrayList arrayListI = null;
        Account account = null;
        String strE = null;
        String strE2 = null;
        ArrayList arrayListI2 = null;
        String strE3 = null;
        int iS = 0;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 2:
                    arrayListI = SafeParcelReader.i(parcel, iQ, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) SafeParcelReader.d(parcel, iQ, Account.CREATOR);
                    break;
                case 4:
                    zL = SafeParcelReader.l(parcel, iQ);
                    break;
                case 5:
                    zL2 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 6:
                    zL3 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 7:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 8:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 9:
                    arrayListI2 = SafeParcelReader.i(parcel, iQ, com.google.android.gms.auth.api.signin.internal.a.CREATOR);
                    break;
                case 10:
                    strE3 = SafeParcelReader.e(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new GoogleSignInOptions(iS, (ArrayList<Scope>) arrayListI, account, zL, zL2, zL3, strE, strE2, (ArrayList<com.google.android.gms.auth.api.signin.internal.a>) arrayListI2, strE3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInOptions[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
