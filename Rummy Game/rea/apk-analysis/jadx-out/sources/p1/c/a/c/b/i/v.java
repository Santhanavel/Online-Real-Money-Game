package p1.c.a.c.b.i;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class v implements Parcelable.Creator<u> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ u createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        List<com.google.android.gms.common.internal.d> listI = u.l;
        LocationRequest locationRequest = null;
        String strE = null;
        String strE2 = null;
        String strE3 = null;
        long jT = Long.MAX_VALUE;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        boolean zL4 = false;
        boolean zL5 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK != 1) {
                switch (iK) {
                    case 5:
                        listI = SafeParcelReader.i(parcel, iQ, com.google.android.gms.common.internal.d.CREATOR);
                        break;
                    case 6:
                        strE = SafeParcelReader.e(parcel, iQ);
                        break;
                    case 7:
                        zL = SafeParcelReader.l(parcel, iQ);
                        break;
                    case 8:
                        zL2 = SafeParcelReader.l(parcel, iQ);
                        break;
                    case 9:
                        zL3 = SafeParcelReader.l(parcel, iQ);
                        break;
                    case 10:
                        strE2 = SafeParcelReader.e(parcel, iQ);
                        break;
                    case 11:
                        zL4 = SafeParcelReader.l(parcel, iQ);
                        break;
                    case 12:
                        zL5 = SafeParcelReader.l(parcel, iQ);
                        break;
                    case 13:
                        strE3 = SafeParcelReader.e(parcel, iQ);
                        break;
                    case 14:
                        jT = SafeParcelReader.t(parcel, iQ);
                        break;
                    default:
                        SafeParcelReader.w(parcel, iQ);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) SafeParcelReader.d(parcel, iQ, LocationRequest.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new u(locationRequest, listI, strE, zL, zL2, zL3, strE2, zL4, zL5, strE3, jT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ u[] newArray(int i) {
        return new u[i];
    }
}
