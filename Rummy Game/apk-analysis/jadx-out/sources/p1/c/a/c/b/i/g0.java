package p1.c.a.c.b.i;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 implements Parcelable.Creator<f0> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ f0 createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        d0 d0Var = null;
        IBinder iBinderR = null;
        IBinder iBinderR2 = null;
        int iS = 1;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                iS = SafeParcelReader.s(parcel, iQ);
            } else if (iK == 2) {
                d0Var = (d0) SafeParcelReader.d(parcel, iQ, d0.CREATOR);
            } else if (iK == 3) {
                iBinderR = SafeParcelReader.r(parcel, iQ);
            } else if (iK != 4) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                iBinderR2 = SafeParcelReader.r(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new f0(iS, d0Var, iBinderR, iBinderR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ f0[] newArray(int i) {
        return new f0[i];
    }
}
