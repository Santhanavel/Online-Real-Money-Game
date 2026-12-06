package p1.c.a.c.b.i;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.m0;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements Parcelable.Creator<d0> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ d0 createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        m0 m0Var = d0.f6960e;
        List<com.google.android.gms.common.internal.d> listI = d0.d;
        String strE = null;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                m0Var = (m0) SafeParcelReader.d(parcel, iQ, m0.CREATOR);
            } else if (iK == 2) {
                listI = SafeParcelReader.i(parcel, iQ, com.google.android.gms.common.internal.d.CREATOR);
            } else if (iK != 3) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                strE = SafeParcelReader.e(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new d0(m0Var, listI, strE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ d0[] newArray(int i) {
        return new d0[i];
    }
}
