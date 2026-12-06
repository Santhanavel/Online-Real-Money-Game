package p1.c.a.c.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Parcelable.Creator<a> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ a createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        byte[] bArrB = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 2) {
                strE = SafeParcelReader.e(parcel, iQ);
            } else if (iK == 3) {
                bArrB = SafeParcelReader.b(parcel, iQ);
            } else if (iK != 4) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                iS = SafeParcelReader.s(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new a(strE, bArrB, iS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ a[] newArray(int i) {
        return new a[i];
    }
}
