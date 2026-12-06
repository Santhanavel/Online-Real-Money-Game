package p1.c.a.c.e.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.x0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements Parcelable.Creator<l> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ l createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        com.google.android.gms.common.b bVar = null;
        x0 x0Var = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                iS = SafeParcelReader.s(parcel, iQ);
            } else if (iK == 2) {
                bVar = (com.google.android.gms.common.b) SafeParcelReader.d(parcel, iQ, com.google.android.gms.common.b.CREATOR);
            } else if (iK != 3) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                x0Var = (x0) SafeParcelReader.d(parcel, iQ, x0.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new l(iS, bVar, x0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ l[] newArray(int i) {
        return new l[i];
    }
}
